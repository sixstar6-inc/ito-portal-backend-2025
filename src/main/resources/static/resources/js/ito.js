$(function () {
    
    subMenuOnOffPosition();
    sideMenuOnOff();
    sideMenuToggle();
    autoTextarea();
});

function subMenuOnOffPosition() {
    const $HB = $('html, body');
    const on = 'active';
    const $tabWrap = $('.tabwrap');
    if(!$tabWrap.length) return;
    const $tabList =  $tabWrap.find('li');
    if($tabList.length < 2) return;
    const $headerHeight = $('.floating-wrap').outerHeight();

    // init
    $.each($tabList, function() {
        const $tg = $(this);
        if($tg.hasClass(on)) {
            $tabWrap.delay(800).animate({scrollLeft: $tg[0].offsetLeft}, 1500);
            setPosition($tg);
        }
    })
    
    $tabList.on('click', function() {
        const $tg = $(this);
        $tg.addClass(on).siblings().removeClass(on);
        $tabWrap.animate({scrollLeft: $tg[0].offsetLeft}, 800);
        setPosition($tg);
    })
    
    function setPosition($tg) {
        const $goTg = $($tg.children().attr('href'));
        if($goTg.length) {
            const $goContent = $goTg.offset().top;
            $HB.animate({scrollTop: $goContent - $headerHeight}, 600)
        }
    }

}

function sideMenuOnOff() {
    const $body = $('body');
    const $sideMenu = $('.side-menu');
    const $aside  = $('.aside');
    const $asideClose  = $aside.find('.aside-close');
    
    $sideMenu.add($asideClose).on('click', function() {
        $aside.add($body).toggleClass('aside-on');
    });
}

function sideMenuToggle() {
    const $asideContents = $('.aside-contents');
    const $asideCate  = $asideContents.find('.category');
    const on = 'active';

    $.each($asideCate, function() {
        const $tg = $(this);
        $tg.on('click', function(e) {
            e.preventDefault();
            $tg.toggleClass(on).siblings($asideCate).removeClass(on)
        })
    })
}

function autoTextarea() {
    const $tgVal = $('.questionbox');
    if(!$tgVal.length) return;
    const _scH = $tgVal[0].scrollHeight;
    const _scHRem = _scH * 0.1;

    $tgVal.css('height', _scHRem + 'rem');

    if($tgVal.val() == "") {
        $tgVal.css('height', '4rem');
    }
}

