package br.com.projeto_1.dao;

import java.sql.*;
import br.com.projeto_1.dto.ClienteDTO;

public class ClienteDAO {

//Atributo do tipo ResultSet utilizado para realizar consultas    
private ResultSet rs = null;
//Manipular o Banco de Dados
private Statement stmt = null;
    

public boolean inserirCliente(ClienteDTO clienteDTO){
    try{
        //Chama o método que esta na classe ConexaoDAO para abrir o banco de dados
        ConexaoDAO.ConectDB();
        //Instancia o Statement que será responsável por executar alguma coisa no banco de dados
        stmt = ConexaoDAO.con.createStatement();
        
        //Comando SQL que será executado no banco de dados
        String comando = "Insert into cliente (nome_cli, logradouro_cli, numero_cli, "
                + "bairro_cli, cidade_cli, estado_cli, cep_cli, cpf_cli, rg_cli) values ( "
                + "'" + clienteDTO.getNome_cli() + "', "
                + "'" + clienteDTO.getLogradouro_cli()+ "', "
                + clienteDTO.getNumero_cli()+ ", "
                + "'" + clienteDTO.getBairro_cli()+ "', "
                + "'" + clienteDTO.getCidade_cli()+ "', "
                + "'" + clienteDTO.getEstado_cli()+ "', "
                + "'" + clienteDTO.getCep_cli()+ "', "
                + "'" + clienteDTO.getCpf_cli()+ "', "
                + "'" + clienteDTO.getRg_cli()+ "') ";
        
        //Executa o comando SQL no Banco de Dados
        stmt.execute(comando.toUpperCase());
        //Da um commit no banco de dados
        ConexaoDAO.con.commit();
        //Fecha o Statement
        stmt.close();
        return true;
    }
    catch (Exception e){
        System.out.println(e.getMessage());
        return false;
    }
    finally{
        ConexaoDAO.CloseDB();
    }
}

public ResultSet consultarCliente(ClienteDTO clienteDTO, int opcao){
    try{
        ConexaoDAO.ConectDB();
        stmt = ConexaoDAO.con.createStatement();
        String comando = "";
        switch (opcao){
            case 1:
                comando = "Select c.* "+
                        "from cliente c "+
                        "where nome_cli like '" + clienteDTO.getNome_cli()+ "%' "+
                        "order by c.nome_cli";
                break;
                
            case 2:
                comando = "Select c.* "+
                        "from cliente c "+
                        "where c.id_cli = " + clienteDTO.getId_cli();
                break;
                
            case 3:
                comando = "Select c.* "+
                        "from cliente c ";
                break;
        }
        
        rs = stmt.executeQuery(comando.toUpperCase());
        return rs;
    }
    catch(Exception e){
        System.out.println(e.getMessage());
        return rs;
    }
}

}