package data;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Categoria; // Assumindo que a classe Categoria existe

public class CategoriaData extends Conexao {

    // --- Incluir (C - Create) ---
    public boolean incluir(Categoria obj) {
        String sql = "INSERT INTO categoria (nome, descricao) VALUES (?, ?)";
        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, obj.getNome());
            ps.setString(2, obj.getDescricao());
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erro ao incluir categoria: " + e.getMessage());
            return false;
        }
        return true;
    }

    // --- Listar (R - Read) ---
    public ArrayList<Categoria> listar() {
        ArrayList<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria order by nome";
        try {
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setIdCategoria(rs.getInt("idCategoria"));
                categoria.setNome(rs.getString("nome"));
                categoria.setDescricao(rs.getString("descricao"));
                lista.add(categoria);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            System.out.println("Erro ao listar categorias: " + e.getMessage());
        }
        return lista;
    }

    // Você precisaria adicionar os métodos 'alterar' e 'excluir' seguindo a mesma lógica.
}