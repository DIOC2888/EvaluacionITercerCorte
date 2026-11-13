package org.example.evaluacionisegundocorte.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.evaluacionisegundocorte.dao.equipoDAO;
import org.example.evaluacionisegundocorte.model.equipo;
import org.example.evaluacionisegundocorte.model.tipo_equipo;

import java.util.List;
import java.util.Optional;

public class ControllerLaboratorioInv {

    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtMarca;
    @FXML
    private ComboBox<String> cmbEstado;
    @FXML
    private TextField txtCantidad;
    @FXML
    private TextField txtNombreFiltro;
    @FXML
    private ComboBox<tipo_equipo> cmbTipo;

    @FXML
    private ComboBox<tipo_equipo> cmbTipoFiltro;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnModificar;


    @FXML
    private TableView<equipo> tblEquipos;
    @FXML
    private TableColumn<equipo, Integer> colId;
    @FXML
    private TableColumn<equipo, String> colNombre;
    @FXML
    private TableColumn<equipo, String> colMarca;
    @FXML
    private TableColumn<equipo, String> colEstado;
    @FXML
    private TableColumn<equipo, Integer> colCantidad;
    @FXML
    private TableColumn<equipo, String> colTipo;

    private final equipoDAO equipoDAO = new equipoDAO();

    private Long idSeleccionado = null;

    @FXML
    void initialize(){
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nombre"));
        colMarca.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("marca"));
        colEstado.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("estado"));
        colCantidad.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("cantidad"));
        colTipo.setCellValueFactory(data -> {
            tipo_equipo tipo_equipo = data.getValue().getTipo_equipo();
            String nombre = tipo_equipo != null
                    ? tipo_equipo.getNombre()
                    : "Sin categoría";

            return new SimpleStringProperty(nombre);
        });


        tblEquipos.getSelectionModel().selectedItemProperty().addListener((
                obs, oldValue, newValue) -> {
            if (newValue != null) {
                selectEquipo(newValue);
            }else{
                idSeleccionado = null;
                actualizarBotones();
            }
        });
        actualizarBotones();

        cargarCategorias();
        clickCargar();
    }


    private void selectEquipo(equipo equipo) {
        idSeleccionado = equipo.getId();
        txtCodigo.setText(String.valueOf(equipo.getCodigo()));
        txtNombre.setText(equipo.getNombre());
        txtMarca.setText(equipo.getMarca());
        cmbEstado.setValue(equipo.getEstado());
        txtCantidad.setText(String.valueOf(equipo.getCantidad()));
        cmbTipoFiltro.setValue(equipo.getTipo_equipo());
        actualizarBotones();
    }


    private void actualizarBotones() {
        boolean sinSeleccio = idSeleccionado == null;
        btnModificar.setDisable(sinSeleccio);
        btnGuardar.setDisable(!sinSeleccio);
    }

    private void cargarCategorias() {
        try {
            List<tipo_equipo> tipo_equipos = new org.example.evaluacionisegundocorte.dao.tipo_equipoDAO().ListarTiposEquipo();
            cmbTipo.setItems(FXCollections.observableArrayList(tipo_equipos));
        } catch (Exception e) {
            e.printStackTrace();

        }
    }


    private equipo obtenerEquipo() {
        String nombre = txtNombre.getText();
        String codigo = txtCodigo.getText();
        String marca = txtMarca.getText();
        String estado = cmbEstado.getValue();
        int cantidad = Integer.valueOf(txtCantidad.getText());
        tipo_equipo tipo_equipo = cmbTipo.getValue();

        equipo equipo = new equipo(codigo, nombre, marca, estado, cantidad, tipo_equipo);
        return equipo;
    }


    @FXML
    private void clickGuardar() {
        try{
            equipo equipo = obtenerEquipo();
            equipoDAO.guardar(equipo);
            clickLimpiar();
            clickCargar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void clickModificar(){
        try{
            equipo equipo = obtenerEquipo();
            equipo.setId(idSeleccionado);
            boolean modificado = equipoDAO.modificar(equipo);

            if(!modificado) {

            }
            clickLimpiar();
            clickCargar();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void clickEliminar(){
        try{
            Alert confirmacion  = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmacion de eliminacion de datos.");
            confirmacion.setHeaderText("Eliminar libro");
            confirmacion.setContentText("¿Desea eliminar el libro seleccionado?");

            Optional<ButtonType> result = confirmacion.showAndWait();
            if(result.isEmpty() || result.get() != ButtonType.OK){
                return;
            }

            boolean eliminado = equipoDAO.eliminar(idSeleccionado);
            if(!eliminado) {
                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setTitle("Error al eliminar equipo");
                alerta.setHeaderText("No se pudo eliminar el equipo");
                alerta.setContentText("El equipo no se pudo eliminar. Por favor, intente nuevamente.");
                alerta.showAndWait();
                return;
            }
            clickLimpiar();
            clickCargar();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML private void clickCargar(){
        try{
            List<equipo > equipos = equipoDAO.listar();
            clickLimpiar();
            tblEquipos.setItems(FXCollections.observableArrayList(equipos));

        }catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    @FXML
    private void clickLimpiar() {
        tblEquipos.getSelectionModel().clearSelection();

        idSeleccionado = null;
        txtNombre.clear();
        txtMarca.clear();
        cmbEstado.setValue(null);
        txtCantidad.clear();
        cmbTipo.getSelectionModel().clearSelection();


        actualizarBotones();

    }

}



