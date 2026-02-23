package id.co.xl.rbt.mybatis.mapper;


import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import id.co.xl.rbt.model.MenuData;

@Mapper
public interface MenuDataMapper {

	@Select("SELECT a.HEADER_NAME as headerName,b.DETAIL_NAME as detailName,b.DETAIL_IMG as detailImg,b.DETAIL_TYPE as detailType, "
			+ "b.DETAIL_MCODE as detailMcode,b.DETAIL_ATTR as detailAttr,b.DETAIL_PURC as detailPurc, b.DETAIL_DESC as detailDesc, "
			+ "b.DETAIL_STARTDATE as detailStartdate, b.DETAIL_ENDDATE as detailEnddate "
			+ "FROM rbtuser.RBT_WEBMOBILE_MENU_HEADER a INNER JOIN rbtuser.RBT_WEBMOBILE_MENU_DETAIL b ON a.HEADER_ID = b.HEADER_ID "
			+ "WHERE a.HEADER_ID=#{value} and a.STATUS='A' and TO_CHAR(SYSDATE,'yyyymmdd') >= b.DETAIL_STARTDATE "
		    + "and TO_CHAR(SYSDATE,'yyyymmdd') <= b.DETAIL_ENDDATE ORDER BY b.CREATED_DATE DESC")
	public List<MenuData> selectMenuDetail(@Param("value") String value);
		
	@Select("select count(*) from rbtuser.RBT_WEBMOBILE_MENU_HEADER a INNER JOIN rbtuser.RBT_WEBMOBILE_MENU_DETAIL b ON a.HEADER_ID = b.HEADER_ID "
			+ "WHERE a.HEADER_ID=#{id} and a.STATUS='A' and TO_CHAR(SYSDATE,'yyyymmdd') >= b.DETAIL_STARTDATE and TO_CHAR(SYSDATE,'yyyymmdd') <= b.DETAIL_ENDDATE")
	public int getTotaldata(@Param("id") int id);
	
	@Select("SELECT thisrow as numRow, headerName,detailName,detailImg,detailType,detailMcode,detailAttr,detailPurc,detailDesc,detailStartdate,detailEnddate "
			+"FROM (SELECT rownum as thisrow, headerName,detailName,detailImg,detailType,detailMcode,detailAttr,detailPurc,detailDesc,detailStartdate,detailEnddate "
				+"from (SELECT a.HEADER_NAME as headerName,b.DETAIL_NAME as detailName,b.DETAIL_IMG as detailImg,b.DETAIL_TYPE as detailType, "	
					+"b.DETAIL_MCODE as detailMcode,b.DETAIL_ATTR as detailAttr,b.DETAIL_PURC as detailPurc, b.DETAIL_DESC as detailDesc, "
					+"b.DETAIL_STARTDATE as detailStartdate, b.DETAIL_ENDDATE as detailEnddate "
					+"FROM rbtuser.RBT_WEBMOBILE_MENU_HEADER a INNER JOIN rbtuser.RBT_WEBMOBILE_MENU_DETAIL b ON a.HEADER_ID = b.HEADER_ID "
						+"WHERE a.HEADER_ID=#{id} and a.STATUS='A' and TO_CHAR(SYSDATE,'yyyymmdd') >= b.DETAIL_STARTDATE and TO_CHAR(SYSDATE,'yyyymmdd') <= b.DETAIL_ENDDATE ORDER BY b.CREATED_DATE ASC)) "			
					+"where thisrow between 1+(#{currPage}-1)*#{PageSize} and (#{currPage}-1)*#{PageSize} + #{PageSize}")
	public List<MenuData> getListMenuPaging(@Param("currPage") int currPage, @Param("PageSize") int PageSize, @Param("id") int id);
}
