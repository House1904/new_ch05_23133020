package murach.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import murach.model.Users; // model (bean) chứa dữ liệu form.

/**
 * Servlet implementation class SurveyFormServlet
 */
public class SurveyFormServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		// Đảm bảo dữ liệu nhập từ form (ví dụ tiếng Việt) được đọc và hiển thị đúng UTF-8.
		
		String url = "/index.html";
		// Biến này lưu đường dẫn sẽ forward đến.
		// Mặc định là /index.html.
		
		String action = request.getParameter("action");
		// Lấy giá trị tham số action từ form (hidden input).
		
		if (action == null) {
			action = "join"; // default action
		}
		
		if (action.equals("join")) {
			url = "/index.html"; // the "join" page
		} else if (action.equals("add")) {
			// get parameters from the request
			String firstName = request.getParameter("firstName");
			String lastName = request.getParameter("lastName");
			String email = request.getParameter("email");
			String gender = request.getParameter("gender");
			String heardFrom = request.getParameter("heardFrom");
			String dateOfBirth = request.getParameter("dob"); // yyyy-MM-dd
			boolean wantsUpdates = request.getParameter("wantsUpdates") != null;
			boolean emailOK = request.getParameter("emailOK") != null;
			String comments = request.getParameter("comments");
			String contactVia = request.getParameter("contactVia");
			
			// store data in User object and save User object in db
			Users user = new Users(firstName, lastName, email, gender, dateOfBirth, heardFrom, wantsUpdates,
					emailOK, comments, contactVia);
			
			// Gán object Users này với tên "user" vào scope (request/session) -> EL đọc được
			request.setAttribute("user", user); 
			// Đặt user vào bên trong request để tiếp tục chuyển tiếp đến thanks.jsp 
			// từ đó trích xuất thuộc tính để in ra kết quả
			url = "/thanks.jsp"; // the "thanks" page
		}
		
		// forward request and response objects to specified URL
		getServletContext().getRequestDispatcher(url).forward(request, response);
		// Cần forward cả request (để truyền dữ liệu và ngữ cảnh) và response 
		// (để resource đích sử dụng để trả kết quả về client).
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}
	// Nếu người dùng gửi request bằng GET (vd. gõ /survey trên URL), servlet sẽ gọi lại doPost.	
}
