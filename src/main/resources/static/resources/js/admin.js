$(document).ready(function(){
	$('#contentId').change(function(){
		var menuName3 = $('#contentId option:selected').text();
		$('#regMenuName3').val(menuName3);
	});
	// modal close
	const closeBtn = document.querySelectorAll('.dialog-close');
	closeBtn.forEach((el) => {
	    el.addEventListener('click', () => {
	        el.closest('dialog').close();
	    })
	});
	// select
	$('select').selectric({
	    maxHeight: 160, // 40*X
	});
});

// modal open
function openModal(ele,documentDto) {
    const tg = `#${ele}`;
    const $tg = document.querySelector(tg);
    $tg.showModal();
    
    let docId = "";
    let docName = "";
    let downLink = "";
    let docType = "";
    // 선택한 문서에 대한 정보(documentDto) 가져와서 화면에 보여줌
    if(documentDto.lengnth != ''){
    	contentId = documentDto.contentId;
    	menuName3 = documentDto.menuName3;
    	docId = documentDto.docId;
        docName = documentDto.docName;
        downLink = documentDto.downLink;
        docType = documentDto.docType;

        $("#contentId2 option").text(menuName3.replace('|',' '));
        $('#contentId2').prop('selectedIndex',contentId).selectric('refresh');
        $("#contentId2 option").val(contentId).prop("selected",true);
        $('#docType2').prop('selectedIndex',docType-1).selectric('refresh');
        $("#docType2").val(docType).prop("selected",true);
        $("#docId").val(docId);
        $("#docName2").val(docName);
        $("#downLink2").val(downLink);
    }
    
}

// 입력값 검증
function confirmModifyData(type){
    	// 등록하기 필수 입력값 검증
       	if(type=='regist'){
       		if($("#contentId").val()==""){
       			alert("세부 내용을 선택해 주세요.");
       			$("#contentId").focus();
       		}else if($("#docType").val()==""){
       			alert("문서 구분을 선택해 주세요.");
       			$("#docType").focus();
       		}else if($.trim($("#docName").val())==""){
           		alert("문서 이름을 입력해 주세요.");
           		$("#docName").focus();
           	}else if($.trim($("#downLink").val())==""){
           		alert("문서 링크를 입력해 주세요.");
           		$("#downLink").focus();
           	}else{
           		registData();
           	};
       	}
		
 	// 수정하기 필수 입력값 검증
 	if(type=='modify'){
 		if($.trim($("#docName2").val())==""){
     		alert("문서 이름을 입력해 주세요.");
     		$("#docName2").focus();
     	}else if($.trim($("#downLink2").val())==""){
     		alert("문서 링크를 입력해 주세요.");
     		$("#downLink2").focus();
     	}else{
     		modifyData();
     	};
 	}
 	
 	// 삭제하기 필수 입력값 검증
 	if(type=='delete'){
 		deleteData();
 	}
 	
 }
