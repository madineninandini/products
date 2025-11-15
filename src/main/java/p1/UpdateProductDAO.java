package p1;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProductDAO {
	public int z=0;
	public int update(ProductBean pb) {
	try {
	Connection con=DBConnection.getCon();
	PreparedStatement ps=con.prepareStatement
	("update product52 set price=?,qty=? where code=?");
	ps.setFloat(1, pb.getPrice());
	ps.setInt(2, pb.getQty());
	ps.setString(3,pb.getCode());
	z=ps.executeUpdate();
	}catch(Exception e) {e.printStackTrace();}
	return z;
	}

}
