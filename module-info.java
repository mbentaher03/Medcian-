module clinique {
	requires javafx.controls;
	requires java.sql;
	requires javafx.fxml;
	
	opens application to javafx.graphics, javafx.fxml;
	opens presentation to javafx.fxml;
	opens util to javafx.fxml;
	opens entities to javafx.base;
	exports application;
	exports presentation;
	exports util;
	exports entities;
	exports metier;
	exports connexion;
}
