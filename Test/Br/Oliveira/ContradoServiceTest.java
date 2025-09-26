package Br.Oliveira;

import Br.Oliveira.service.dao.ContratoDao;
import Br.Oliveira.service.dao.IContratoDao;
import Br.Oliveira.service.mocks.IContratoDaoMock;
import org.junit.Assert;
import org.junit.Test;
import Br.Oliveira.service.ContratoService;
import Br.Oliveira.service.IcontratoService;

public class ContradoServiceTest {

    @Test
    public void salvarTest () {
        IContratoDao dao = new IContratoDaoMock();
        IcontratoService service = new ContratoService(dao);
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);
    }
    @Test(expected = UnsupportedOperationException.class)
    public void EsperadoErroComBancoDeDadosTest () {
        IContratoDao dao = new ContratoDao();
        IcontratoService service = new ContratoService(dao);
        String retorno = service.salvar();
        Assert.assertEquals("Sucesso", retorno);

    }
    @Test
    public void ErroAoBuscarCliente () {
        IContratoDao dao = new ContratoDao();
        IcontratoService service = new ContratoService(dao);
        String retorno = service.buscar();
        Assert.assertEquals("Buscando Cliente", retorno);
    }
    @Test
    public void ExcluindoCliente () {
        IContratoDao dao = new ContratoDao();
        IcontratoService service = new ContratoService(dao);
        String retorno = service.Excluir();
        Assert.assertEquals("Excluindo Cliente", retorno);
    }
    @Test
    public void AtualizandoLista () {
        IContratoDao dao = new ContratoDao();
        IcontratoService service = new ContratoService(dao);
        String retorno = service.Atualizar();
        Assert.assertEquals("Atualizando banco de dados", retorno);
    }
}
