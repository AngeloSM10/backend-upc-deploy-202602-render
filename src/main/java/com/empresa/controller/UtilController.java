package com.empresa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.DataCatalogo;
import com.empresa.service.DataCatalogoService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class UtilController {

	private final DataCatalogoService dataCatalogoService;

	@GetMapping("/listaEstadoMesa")
	@ResponseBody
	public List<DataCatalogo> listaEstadoMesa() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_ESTADO_MESA);
	}

	@GetMapping("/listaCategoriaPlato")
	@ResponseBody
	public List<DataCatalogo> listaCategoriaPlato() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_CATEGORIA_PLATO);
	}

	@GetMapping("/listaEstadoPedido")
	@ResponseBody
	public List<DataCatalogo> listaEstadoPedido() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_ESTADO_PEDIDO);
	}

	@GetMapping("/listaMetodoPago")
	@ResponseBody
	public List<DataCatalogo> listaMetodoPago() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_04_METODO_PAGO);
	}

	@GetMapping("/listaUnidadDeMedida")
	@ResponseBody
	public List<DataCatalogo> listaUnidadDeMedida() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_UNIDAD_DE_MEDIDA);
	}
}