<?xml version="1.0" encoding="UTF-8"?>

        <?import javafx.geometry.Insets?>
        <?import javafx.scene.control.Button?>
        <?import javafx.scene.control.ComboBox?>
        <?import javafx.scene.control.Label?>
        <?import javafx.scene.control.ScrollPane?>
        <?import javafx.scene.control.Separator?>
        <?import javafx.scene.control.TableColumn?>
        <?import javafx.scene.control.TableView?>
        <?import javafx.scene.control.TextField?>
        <?import javafx.scene.layout.ColumnConstraints?>
        <?import javafx.scene.layout.GridPane?>
        <?import javafx.scene.layout.HBox?>
        <?import javafx.scene.layout.VBox?>

<VBox xmlns="http://javafx.com/javafx/21" xmlns:fx="http://javafx.com/fxml/1"
fx:controller="cl.duoc.demaciahmangastore.controller.MainController"
spacing="12" prefWidth="1200" prefHeight="680" style="-fx-font-size: 13px;">
    <padding>
        <Insets top="16" right="16" bottom="16" left="16"/>
    </padding>

    <Label text="Demaciah Manga Store — Inventario de libros" style="-fx-font-size: 18px; -fx-font-weight: bold;"/>

    <HBox spacing="16" VBox.vgrow="ALWAYS">

        <!-- Formularios (libro y editorial) -->
        <ScrollPane fitToWidth="true" hbarPolicy="NEVER" prefWidth="380" minWidth="380">
            <VBox spacing="10">
                <padding>
                    <Insets top="4" right="10" bottom="4" left="4"/>
                </padding>

                <!-- Datos generales del libro -->
                <Label text="Datos generales del libro" style="-fx-font-weight: bold;"/>
                <GridPane hgap="10" vgap="8">
                    <columnConstraints>
                        <ColumnConstraints minWidth="118"/>
                        <ColumnConstraints hgrow="ALWAYS"/>
                    </columnConstraints>
                    <Label text="Tipo" GridPane.rowIndex="0" GridPane.columnIndex="0"/>
                    <ComboBox fx:id="cbTipo" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="0" GridPane.columnIndex="1"/>
                    <Label text="Código" GridPane.rowIndex="1" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtCodigo" promptText="MNG-0001 / CMC-0001"
GridPane.rowIndex="1" GridPane.columnIndex="1"/>
                    <Label text="Título" GridPane.rowIndex="2" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtTitulo" GridPane.rowIndex="2" GridPane.columnIndex="1"/>
                    <Label text="Autor" GridPane.rowIndex="3" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtAutor" GridPane.rowIndex="3" GridPane.columnIndex="1"/>
                    <Label text="Páginas" GridPane.rowIndex="4" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtPaginas" promptText="100 a 600"
GridPane.rowIndex="4" GridPane.columnIndex="1"/>
                    <Label text="Número de tomo" GridPane.rowIndex="5" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtTomo" promptText="1 a 100"
GridPane.rowIndex="5" GridPane.columnIndex="1"/>
                    <Label text="Editorial" GridPane.rowIndex="6" GridPane.columnIndex="0"/>
                    <ComboBox fx:id="cbEditorial" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="6" GridPane.columnIndex="1"/>
                    <Label text="Estado" GridPane.rowIndex="7" GridPane.columnIndex="0"/>
                    <ComboBox fx:id="cbEstado" maxWidth="Infinity" disable="true"
GridPane.rowIndex="7" GridPane.columnIndex="1"/>
                </GridPane>

                <!-- Datos propios del Manga -->
                <VBox fx:id="boxManga" spacing="8">
                    <Separator/>
                    <Label text="Datos del manga"/>
                    <GridPane hgap="10" vgap="8">
                        <columnConstraints>
                            <ColumnConstraints minWidth="118"/>
                            <ColumnConstraints hgrow="ALWAYS"/>
                        </columnConstraints>
                        <Label text="Demografía" GridPane.rowIndex="0" GridPane.columnIndex="0"/>
                        <ComboBox fx:id="cbDemografia" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="0" GridPane.columnIndex="1"/>
                        <Label text="Género" GridPane.rowIndex="1" GridPane.columnIndex="0"/>
                        <ComboBox fx:id="cbGenero" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="1" GridPane.columnIndex="1"/>
                    </GridPane>
                </VBox>

                <!-- Datos propios del Cómic -->
                <VBox fx:id="boxComic" spacing="8">
                    <Separator/>
                    <Label text="Datos del cómic"/>
                    <GridPane hgap="10" vgap="8">
                        <columnConstraints>
                            <ColumnConstraints minWidth="118"/>
                            <ColumnConstraints hgrow="ALWAYS"/>
                        </columnConstraints>
                        <Label text="Franquicia" GridPane.rowIndex="0" GridPane.columnIndex="0"/>
                        <ComboBox fx:id="cbFranquicia" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="0" GridPane.columnIndex="1"/>
                        <Label text="Tipo de edición" GridPane.rowIndex="1" GridPane.columnIndex="0"/>
                        <ComboBox fx:id="cbTipoEdicion" promptText="Seleccione" maxWidth="Infinity"
GridPane.rowIndex="1" GridPane.columnIndex="1"/>
                    </GridPane>
                </VBox>

                <Separator/>
                <HBox spacing="8">
                    <Button fx:id="btnRegistrar" text="Registrar libro" defaultButton="true"
prefWidth="130" onAction="#onRegistrar"/>
                    <Button fx:id="btnCancelar" text="Cancelar edición" onAction="#onCancelar"/>
                </HBox>

                <!-- Editorial -->
                <Separator/>
                <Label text="Editorial" style="-fx-font-weight: bold;"/>
                <GridPane hgap="10" vgap="8">
                    <columnConstraints>
                        <ColumnConstraints minWidth="118"/>
                        <ColumnConstraints hgrow="ALWAYS"/>
                    </columnConstraints>
                    <Label text="RUT" GridPane.rowIndex="0" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtRutEditorial" promptText="12345678-5"
GridPane.rowIndex="0" GridPane.columnIndex="1"/>
                    <Label text="Nombre" GridPane.rowIndex="1" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtNombreEditorial" GridPane.rowIndex="1" GridPane.columnIndex="1"/>
                    <Label text="Teléfono" GridPane.rowIndex="2" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtTelefonoEditorial" promptText="9 dígitos"
GridPane.rowIndex="2" GridPane.columnIndex="1"/>
                    <Label text="Correo electrónico" GridPane.rowIndex="3" GridPane.columnIndex="0"/>
                    <TextField fx:id="txtCorreoEditorial" GridPane.rowIndex="3" GridPane.columnIndex="1"/>
                </GridPane>
                <Button text="Registrar editorial"
prefWidth="150" onAction="#onRegistrarEditorial"/>
            </VBox>
        </ScrollPane>

        <!-- Tabla de libros -->
        <VBox spacing="8" HBox.hgrow="ALWAYS">
            <TableView fx:id="tabla" VBox.vgrow="ALWAYS">
                <columns>
                    <TableColumn fx:id="colId" text="ID" prefWidth="40"/>
                    <TableColumn fx:id="colTipo" text="Tipo" prefWidth="70"/>
                    <TableColumn fx:id="colCodigo" text="Código" prefWidth="90"/>
                    <TableColumn fx:id="colTitulo" text="Título" prefWidth="200"/>
                    <TableColumn fx:id="colAutor" text="Autor" prefWidth="130"/>
                    <TableColumn fx:id="colTomo" text="Tomo" prefWidth="55"/>
                    <TableColumn fx:id="colEditorial" text="Editorial" prefWidth="130"/>
                    <TableColumn fx:id="colEstado" text="Estado" prefWidth="95"/>
                    <TableColumn fx:id="colPrecio" text="Precio de venta" prefWidth="110"/>
                </columns>
            </TableView>
            <HBox spacing="8">
                <Button text="Editar" onAction="#onEditar"/>
                <Button text="Eliminar" onAction="#onEliminar"/>
                <Button text="Avanzar estado" onAction="#onAvanzarEstado"/>
                <Button text="Generar etiqueta" onAction="#onGenerarEtiqueta"/>
            </HBox>
            <HBox spacing="24">
                <Label fx:id="lblValorTotal" text="Valor total del inventario: $0"
style="-fx-font-weight: bold;"/>
                <Label fx:id="lblDisponibles" text="Disponibles para venta: 0"/>
            </HBox>
        </VBox>
    </HBox>

    <!-- Área de mensajes -->
    <Label fx:id="lblMensaje" maxWidth="Infinity" minHeight="34" wrapText="true"/>
</VBox>
