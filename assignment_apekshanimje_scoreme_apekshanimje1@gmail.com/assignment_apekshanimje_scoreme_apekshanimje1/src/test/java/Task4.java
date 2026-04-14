import org.junit.jupiter.api.Test;
import org.mockito.*;

import javax.sql.DataSource;
import java.sql.*;

import static org.mockito.Mockito.*;

class Task5Test {

    @Test
    void shouldCloseAllResources() throws Exception {

        DataSource ds = mock(DataSource.class);
        Connection conn = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        when(ds.getConnection()).thenReturn(conn);
        when(conn.prepareStatement(anyString())).thenReturn(ps);
        when(ps.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(false);

        ReportDAO dao = new ReportDAO();
        dao.dataSource = ds;

        dao.fetchMonthlyReport("acc1", 1, 2024);

        // ✅ Verify resources are closed
        verify(rs).close();
        verify(ps).close();
        verify(conn).close();
    }
}