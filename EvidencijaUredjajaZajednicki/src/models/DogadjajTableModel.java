/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import domain.Dogadjaj;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;


public class DogadjajTableModel extends AbstractTableModel {

    private ArrayList<Dogadjaj> dogadjaji;
    String[] columns = { "Naziv", "Datum od", "Datum do", "Administrator"};

    public DogadjajTableModel(ArrayList<Dogadjaj> dogadjaji) {
        this.dogadjaji = dogadjaji;
    }

    public ArrayList<Dogadjaj> getDogadjaji() {
        return dogadjaji;
    }

    public void setDogadjaji(ArrayList<Dogadjaj> dogadjaji) {
        this.dogadjaji = dogadjaji;
    }

    @Override
    public int getRowCount() {
        if (dogadjaji == null) {
            return 0;
        }
        return dogadjaji.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Dogadjaj dogadjaj = dogadjaji.get(rowIndex);
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy.");
        switch (columnIndex) {
//            case 0:
//                return dogadjaj.getId();
            case 0:
                return dogadjaj.getNaziv();
            case 1:
                return sdf.format(dogadjaj.getDatumOd());
            case 2:
                return sdf.format(dogadjaj.getDatumDo());
            case 3:
                return dogadjaj.getAdministrator();
            default:
                return "n/a";
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
}
