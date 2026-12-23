package wo1261931780.stjavaWeb.history.aaa027javaweb20220726.web.servlet;

import com.alibaba.fastjson2.JSON;
import wo1261931780.stjavaWeb.history.aaa027javaweb20220726.pojo.Bbb029TbBrand;
import wo1261931780.stjavaWeb.history.aaa027javaweb20220726.service.Bbb031brandService;
import wo1261931780.stjavaWeb.history.aaa027javaweb20220726.service.impl.Bbb030BrandServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/selectAllServlet")
/**
 * @author liujiajun_junw
 */
public class Bbb034SelectAllServlet extends HttpServlet {

	private final Bbb031brandService bbb031brandService = new Bbb030BrandServiceImpl();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		// 1. 调用service查询
		List<Bbb029TbBrand> brands = bbb031brandService.selectAll();

		// 2. 转为JSON
		String jsonString = JSON.toJSONString(brands);

		// 3. 写数据
		response.setContentType("text/json;charset=utf-8");
		response.getWriter().write(jsonString);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb034SelectAllServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		this.doGet(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb034SelectAllServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
