package so;

import database.DatabaseBroker;
import domain.AbstractDomainObject;
import java.sql.SQLException;

public abstract class AbstractSO {

    protected DatabaseBroker databaseBroker;

    public AbstractSO() throws Exception {
        this.databaseBroker = DatabaseBroker.getInstance();
    }

    protected abstract void validate(AbstractDomainObject ado) throws Exception;

    protected abstract void execute(AbstractDomainObject ado) throws Exception;

    public void executeOperation(AbstractDomainObject ado) throws Exception {
        try {
            validate(ado);
            execute(ado);
            commit();
        } catch (Exception e) {
            rollback();
            throw e;
        }
    }

    public void commit() throws SQLException {
        databaseBroker.getConnection().commit();
    }

    public void rollback() throws SQLException {
        databaseBroker.getConnection().rollback();
    }
}
