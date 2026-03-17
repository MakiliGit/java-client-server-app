/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import domain.Uredjaj;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;


public class UredjajTableModel extends AbstractTableModel {

    private ArrayList<Uredjaj> uredjaji;
    String[] columns = { "Model", "Proizvođač", "Tip", "Administrator"};

    public UredjajTableModel(ArrayList<Uredjaj> uredjaji) {
        this.uredjaji = uredjaji;
    }

    public ArrayList<Uredjaj> getUredjaji() {
        return uredjaji;
    }

    public void setUredjaji(ArrayList<Uredjaj> uredjaji) {
        this.uredjaji = uredjaji;
    }

    @Override
    public int getRowCount() {
        if (uredjaji == null) {
            return 0;
        }
        return uredjaji.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Uredjaj uredjaj = uredjaji.get(rowIndex);

        switch (columnIndex) {
//            case 0:
//                return uredjaj.getId();
            case 0:
                return uredjaj.getModel();
            case 1:
                return uredjaj.getProizvodjac();
            case 2:
                return uredjaj.getTip();
            case 3:
                return uredjaj.getAdministrator();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

}
