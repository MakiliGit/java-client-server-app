/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import domain.Zaduzenje;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class ZaduzenjeTableModel extends AbstractTableModel {

    private ArrayList<Zaduzenje> lista;
    String[] columns = {"Model", "Proizvođač", "Tip", "Administrator", "Datum zaduzenja", "Odgovorni admin"};

    public ZaduzenjeTableModel(ArrayList<Zaduzenje> lista) {
        this.lista = lista;
    }

    public ArrayList<Zaduzenje> getZaduzenje() {
        return lista;
    }

    public void setZaduzenje(ArrayList<Zaduzenje> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        if (lista == null) {
            return 0;
        }
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Zaduzenje zaduzenje = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return zaduzenje.getUredjaj().getModel();
            case 1:
                return zaduzenje.getUredjaj().getProizvodjac();
            case 2:
                return zaduzenje.getUredjaj().getTip();
            case 3:
                return zaduzenje.getUredjaj().getAdministrator();
            case 4:
                return new SimpleDateFormat("dd.MM.yyyy.").format(zaduzenje.getDatum());
            case 5:
                return zaduzenje.getAdministrator();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

}
