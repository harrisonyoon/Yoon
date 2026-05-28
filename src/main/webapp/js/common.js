/* =====================================================
   연계 통합관리 포털 - 공통 JS
   ===================================================== */

/* CSRF 토큰 전역 설정 */
$(function () {
    var token  = $('meta[name="_csrf"]').attr('content');
    var header = $('meta[name="_csrf_header"]').attr('content');
    if (token && header) {
        $(document).ajaxSend(function (e, xhr) {
            xhr.setRequestHeader(header, token);
        });
    }

    /* 세션 만료 공통 처리 */
    $(document).ajaxComplete(function (e, xhr) {
        if (xhr.status === 401) {
            alert('세션이 만료되었습니다. 다시 로그인해주세요.');
            location.href = CTX + '/auth/loginView.do';
        }
    });
});

/* 컨텍스트 루트 (JSP에서 주입) */
var CTX = CTX || '';

/* ---- 공통 AJAX 래퍼 ---- */
var portal = portal || {};

/**
 * GET AJAX 요청
 */
portal.get = function (url, params, successFn, errorFn) {
    $.ajax({
        type: 'GET',
        url:  CTX + url,
        data: params,
        dataType: 'json',
        success: function (res) {
            if (res.success) {
                if (typeof successFn === 'function') successFn(res);
            } else {
                portal.alert(res.message || '처리 중 오류가 발생했습니다.');
            }
        },
        error: function (xhr) {
            if (typeof errorFn === 'function') {
                errorFn(xhr);
            } else {
                portal.alert('서버 통신 오류가 발생했습니다. (' + xhr.status + ')');
            }
        }
    });
};

/**
 * POST AJAX 요청 (JSON Body)
 */
portal.post = function (url, data, successFn, errorFn) {
    $.ajax({
        type: 'POST',
        url:  CTX + url,
        contentType: 'application/json;charset=UTF-8',
        data: JSON.stringify(data),
        dataType: 'json',
        success: function (res) {
            if (res.success) {
                if (typeof successFn === 'function') successFn(res);
            } else {
                portal.alert(res.message || '처리 중 오류가 발생했습니다.');
            }
        },
        error: function (xhr) {
            if (typeof errorFn === 'function') errorFn(xhr);
            else portal.alert('서버 통신 오류(' + xhr.status + ')');
        }
    });
};

/**
 * 삭제 확인 후 DELETE 요청
 */
portal.del = function (url, params, successFn) {
    if (!confirm('삭제하시겠습니까? 이 작업은 되돌릴 수 없습니다.')) return;
    $.ajax({
        type: 'DELETE',
        url:  CTX + url,
        data: params,
        dataType: 'json',
        success: function (res) {
            if (res.success) {
                portal.toast('삭제되었습니다.');
                if (typeof successFn === 'function') successFn(res);
            } else {
                portal.alert(res.message);
            }
        }
    });
};

/**
 * 알림 모달
 */
portal.alert = function (msg, callback) {
    // 브라우저 기본 alert 사용 (실제 환경에서는 커스텀 모달로 교체 권장)
    alert(msg);
    if (typeof callback === 'function') callback();
};

/**
 * 토스트 메시지
 */
portal.toast = function (msg) {
    var $toast = $('<div class="toast-msg">' + msg + '</div>').css({
        position: 'fixed', bottom: '20px', right: '20px',
        background: '#333', color: '#fff', padding: '10px 20px',
        borderRadius: '4px', zIndex: 9999, fontSize: '13px',
        boxShadow: '0 4px 12px rgba(0,0,0,.2)'
    });
    $('body').append($toast);
    setTimeout(function () { $toast.fadeOut(300, function () { $toast.remove(); }); }, 2500);
};

/**
 * 모달 열기/닫기
 */
portal.openModal = function (id) { $('#' + id).addClass('active'); };
portal.closeModal = function (id) { $('#' + id).removeClass('active'); };

/* 모달 외부 클릭 닫기 */
$(document).on('click', '.modal-overlay', function (e) {
    if ($(e.target).hasClass('modal-overlay')) {
        $(this).removeClass('active');
    }
});

/**
 * 숫자 천 단위 콤마
 */
portal.numberWithComma = function (n) {
    return String(n).replace(/\B(?=(\d{3})+(?!\d))/g, ',');
};

/**
 * 날짜 포맷 (YYYYMMDD → YYYY-MM-DD)
 */
portal.formatDate = function (str) {
    if (!str || str.length < 8) return str;
    return str.replace(/(\d{4})(\d{2})(\d{2})/, '$1-$2-$3');
};

/**
 * 상태 배지 HTML 반환
 */
portal.badge = function (code, name) {
    var cls = 'badge-' + (code || '').toLowerCase();
    return '<span class="badge ' + cls + '">' + (name || code) + '</span>';
};

/**
 * 페이지 이동 (searchVO 폼 기반)
 */
portal.goPage = function (page, formId) {
    var $form = $('#' + (formId || 'searchForm'));
    $form.find('input[name=pageIndex]').val(page);
    $form.submit();
};
