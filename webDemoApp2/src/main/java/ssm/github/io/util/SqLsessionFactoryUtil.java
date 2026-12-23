package ssm.github.io.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

/**
 * Created by Intellij IDEA.
 * Project:show
 * Package:demo.util
 *
 * @param
 * @author liujiajun_junw
 * @Date 2022-07-21-24  星期二
 * @description
 * @return
 * @exception
 */
public class SqLsessionFactoryUtil {
	public SqLsessionFactoryUtil() {


	}

	private static SqlSessionFactory sqlSessionFactory;// 提升作用域
	// 新建一个成员变量


	static {
		try {
			String resource = "mybatis-config.xml";
			InputStream inputStream = Resources.getResourceAsStream(resource);
			sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
		} catch (IOException e) {
			java.util.logging.Logger.getLogger(SqLsessionFactoryUtil.class.getName()).log(java.util.logging.Level.WARNING, "Exception occurred", e);
		}
	}

	public static SqlSessionFactory getSqlSessionFactory() {
		return sqlSessionFactory;
	}


}
