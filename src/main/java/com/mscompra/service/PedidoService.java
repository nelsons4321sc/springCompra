package com.mscompra.service;

import com.mscompra.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mscompra.controller.PedidoController;
import com.mscompra.model.Pedido;



@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class PedidoService {

	private  final PedidoRepository pedidoRepository;
	
	public Pedido salvar(Pedido pedido)	{
		return 	pedidoRepository.save(pedido);
	}
	

}
