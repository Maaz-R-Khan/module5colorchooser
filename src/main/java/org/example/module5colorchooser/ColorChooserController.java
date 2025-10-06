package org.example.module5colorchooser;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.NumberStringConverter;

public class ColorChooserController {

    @FXML private Slider redSlider, greenSlider, blueSlider, alphaSlider;
    @FXML private TextField redTextField, greenTextField, blueTextField, alphaTextField;
    @FXML private Rectangle colorRectangle;

    @FXML
    public void initialize() {

        redSlider.setMin(0);   redSlider.setMax(255); redSlider.setValue(0);
        greenSlider.setMin(0); greenSlider.setMax(255); greenSlider.setValue(0);
        blueSlider.setMin(0);  blueSlider.setMax(255); blueSlider.setValue(0);
        alphaSlider.setMin(0); alphaSlider.setMax(1.0); alphaSlider.setValue(1.0);

        var num = new NumberStringConverter();
        Bindings.bindBidirectional(redTextField.textProperty(),   redSlider.valueProperty(),   num);
        Bindings.bindBidirectional(greenTextField.textProperty(), greenSlider.valueProperty(), num);
        Bindings.bindBidirectional(blueTextField.textProperty(),  blueSlider.valueProperty(),  num);
        Bindings.bindBidirectional(alphaTextField.textProperty(), alphaSlider.valueProperty(), num);


        colorRectangle.fillProperty().bind(Bindings.createObjectBinding(() ->
                        new Color(redSlider.getValue()/255.0,
                                greenSlider.getValue()/255.0,
                                blueSlider.getValue()/255.0,
                                alphaSlider.getValue()),
                redSlider.valueProperty(),
                greenSlider.valueProperty(),
                blueSlider.valueProperty(),
                alphaSlider.valueProperty()));
    }
}