tinymce.init({
	/*selector: "textarea.tinymce",
	style_formats_merge: true,
	plugins: "editorData",
	mewnubar: "insert",
	toolbar: "editorData",
	nonbreaking_force_tab: true,
	plugins: "advlist",
    advlist_bullet_styles: "square"
	theme_advanced_buttons1 : "undo,redo,|,bold,italic,underline,|,justifyleft,justifycenter,justifyright,fontselect,fontsizeselect,|,forecolor,backcolor,link,unlink,image,charmap,emotions",
	theme_advanced_buttons2 : "",
	theme_advanced_buttons3 : "",
	toolbar: "insertfile undo redo | styleselect | bold italic | alignleft aligncenter alignright alignjustify | bullist numlist outdent indent | l ink image | print preview media fullpage | forecolor backcolor emoticons", 
	image_advtab: true,
	toolbar: "undo,redo,|,bold,italic,underline,|,justifyleft,justifycenter,justifyright,fontselect,fontsizeselect,|,forecolor,backcolor,link,unlink,image,charmap,emotions",*/
	selector: 'textarea.tinymce',
	  height: 500,
	  plugins: [
		'advlist autolink lists link image charmap print preview anchor',
		'searchreplace visualblocks code fullscreen',
		'insertdatetime media table paste code nonbreaking'
	  ],
	  toolbar: 'insertfile undo redo | styleselect | bold italic | alignleft aligncenter alignright alignjustify ',
	  browser_spellcheck : true,
	  content_style: ".mce-content-body {font-size:15px;font-family:Arial,sans-serif;}",
	  nonbreaking_force_tab: true,
	  forced_root_block: false
	
}); 