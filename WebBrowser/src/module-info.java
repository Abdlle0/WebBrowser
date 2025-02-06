/**
 * 
 */
/**
 * 
 */
module WebBrowser {
	requires javafx.graphics;
	requires javafx.base;
	requires javafx.controls;
	requires javafx.fxml;
	requires javafx.web;
	requires javafx.media;
	requires javafx.swing;
	
	opens webBrowser to javafx.fxml;
	
	exports webBrowser to javafx.graphics;
	
	
	
}