package Br.Oliveira.service;

import Br.Oliveira.service.dao.IContratoDao;

public class ContratoService implements IcontratoService{

    private IContratoDao contratoDao;
    public ContratoService(IContratoDao dao) {
        this.contratoDao = dao;
    }

    @Override
    public String salvar() {
        contratoDao.salvar();
        return "Sucesso";
    }

    @Override
    public String buscar() {
        return "Buscando Cliente";
    }

    @Override
    public String Excluir() {
        return "Excluindo Cliente";
    }

    @Override
    public String Atualizar() {
        return "Atualizando banco de dados";
    }
}
