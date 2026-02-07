package programtopicInheritance;

public class UserMainMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       Guest gt = new Guest();
       gt.read();
       
       Developer  dr= new Developer();
       dr.read();
       dr.write();
       
       Admin ad= new Admin();
       ad.read();
       ad.write();
       ad.Manage();
	}

}
