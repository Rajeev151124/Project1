var imgorgH, imgorgW;
var modalON=false;
var imgTitle;

$(document).ready(function() {
  	$(window).resize(function(){
        $('.loader').css({
            'top':($(window).height()-$('.loader').outerHeight())/2+$(document).scrollTop(),
            'left':($(window).width()-$('.loader').outerWidth())/2+$(document).scrollLeft()
        });

        if(modalON) {
      		$('.modal1').css({
      			'top':($(window).height()-$('.modal1').outerHeight())/2+$(document).scrollTop(),
      			'left':($(window).width()-$('.modal1').outerWidth())/2+$(document).scrollLeft()
      		});
        }
  	});
	
    $(".disp").live('click', function (event) { 
        var clickedImg = $(this).find('img');
        $(".loader").show();
        $(window).resize();

        if($('.enlarged-img').attr('src'))  { //if <img> has src attr remove it
		
            $('.enlarged-img').removeAttr('src');
        }
        $(".enlarged-img").attr("src",clickedImg.attr("src"));

        return false;
    });

    $(".enlarged-img").load(function()  {

	console.log("Inside Enlarged Image Load.");
        $(".loader").hide();

        modalOpen(400);
        positionImg();

    	  var w,h;
        w=$(this).width();
        h=$(this).height();

        $('.modal1 .image-title').text(imgTitle);
        $(".modal1").css({'height':h,'width':w});
        $(window).resize();
        
    }).error(function () { 
        /*alert("Can't Load image.");*/
    });

    function realSize(){
        var orgImg = $('.enlarged-img');
        var newImg = new Image();
        newImg.src=orgImg.attr('src');
        imgorgH = newImg.height;
        imgorgW = newImg.width;
    }

    function positionImg()  {
        var windowH, windowW, minHdiff, minVdiff, diffH, diffV;
        var newW,newH;
        
        realSize();

        windowW = $(window).innerWidth();
        windowH = $(window).innerHeight();

        minHdiff = (windowW/10)*2;
        minVdiff = (windowH/10)*2;

        diffH = windowW - imgorgW;
        diffV = windowH - imgorgH;

        //calculate new width
        if((windowW-minHdiff)>=imgorgW)
          newW=imgorgW;
        else
          newW=(windowW-minHdiff);


        if((windowH-minVdiff)>=imgorgH)
          newH=imgorgH;
        else
          newH=(windowH-minVdiff);

       $(".enlarged-img").css({"width":"auto","height":"auto"});
       //auto adjust width or height if other changes in below code

       if(diffH<=minHdiff && diffV<=minVdiff) {
          if(diffH<=diffV) 
            $(".enlarged-img").css("width",newW);
          else
            $(".enlarged-img").css("height",newH);
       }
       else if(diffH<=minHdiff) //recalculate image width
       {
          $(".enlarged-img").css("width",newW);
       }
       else if(diffV<=minVdiff) //recalculate image height
       {
         $(".enlarged-img").css("height",newH);
       }

    }

    $(".modal1").hover(function()  {
      $(".close").stop(true,true).fadeIn('fast');
    },function(){
      $(".close").stop(true,true).fadeOut('fast');
    });

    $('.modal-bg1').click(function() {
    	modalClose(400);
    });

    $('.close').click(function()  {
      modalClose(400);
      return false;
    });

    function modalOpen(delay) {
      modalON=true;
    	$('.modal-bg1').stop().fadeIn(delay/2);
      $('.modal1').css({'opacity':0,'display':'block'});
    	$('.modal1').stop().delay(delay/2).animate({'opacity':1},delay);
    }

    function modalClose(delay)  {
        $('.modal1').stop().fadeOut(delay/2);
        $('.modal-bg1').stop().delay(delay/2).fadeOut(delay,function(){
             $('.modal1').removeAttr('style');
             $('.modal-bg1').removeAttr('style');
            modalON=false;
        });
    }
});