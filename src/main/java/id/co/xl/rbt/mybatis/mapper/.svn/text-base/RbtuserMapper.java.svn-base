package id.co.xl.rbt.mybatis.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Param;
import id.co.xl.rbt.model.Config;
import id.co.xl.rbt.model.MenuData;

import java.util.List;

@Mapper
public interface RbtuserMapper {
	
	@Select("select channel, header, name, value, description "
			+ "from rbt_config "
			+ "where channel='all' and rownum < 10")
	public List<Config> selectSampleAllConfig();
	
	@Select("select channel, header, name, value, description from rbt_config where channel='webmobile' and name=#{value}")
	public List<Config> selectConfigWhereName(@Param("value") String value);
	
	@Select("SELECT a.HEADER_NAME as headerName,b.DETAIL_NAME as detailName,b.DETAIL_LINK as detailLink,b.DETAIL_IMG as detailImg, "
			+ "b.DETAIL_TYPE as detailType,b.DETAIL_MCODE as detailMcode,b.DETAIL_VCODE as detailVcode,b.DETAIL_ARTIST as detailArtist, "
			+ "b.DETAIL_TITLE as detailTitle, b.DETAIL_ATTR as detailAttr "
			+ "FROM RBT_WEBMOBILE_MENU_HEADER a INNER JOIN RBT_WEBMOBILE_MENU_DETAIL b ON a.HEADER_ID = b.HEADER_ID "
			+ "WHERE a.HEADER_ID=#{value} and a.STATUS='A' ORDER BY b.CREATED_DATE ASC")
	public List<MenuData> selectWebMobileMenuDetail(@Param("value") String value);
}