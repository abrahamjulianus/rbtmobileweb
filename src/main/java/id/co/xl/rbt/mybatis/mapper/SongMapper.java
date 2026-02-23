package id.co.xl.rbt.mybatis.mapper;


import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Select;

import id.co.xl.rbt.model.Song;

@Mapper
public interface SongMapper {

	@Results(value={
		@Result(property="numRow", column="rownum"),
		@Result(property="mcode", column="mcode"),
		@Result(property="vcode", column="vcode"),
		@Result(property="mcodeOrder", column="mcode_order"),
		@Result(property="clip_name", column="clip_name"),
		@Result(property="singer", column="singer")
	})
	@Select("select * from ( "
			+ "select rownum, mcode, mcode_order, vcode, clip_name, singer "
				+ "from view_topdown_soundlist "
				+ "order by mcode_order asc "
			+ ") "
			+ "where rownum <= 4")
	public List<Song> getTopChart();
	
	@Results(value={
			@Result(property="numRow", column="rownum"),
			@Result(property="mcode", column="mcode"),
			@Result(property="vcode", column="vcode"),
			@Result(property="mcodeOrder", column="mcode_order"),
			@Result(property="clip_name", column="clip_name"),
			@Result(property="singer", column="singer")
		})
	@Select("select * from ( "
			+ "select rownum, mcode, mcode_order, vcode, clip_name, singer "
				+ "from view_new_soundlist "
				+ "order by mcode_order asc "
			+ ") "
			+ "where rownum <= 4")
	public List<Song> getNewChart();
	
	@Select("SELECT a as numRow,MCODE_ORDER as mcodeOrder,MCODE as mcode,VCODE as vcode,CLIP_NAME as clip_name,SINGER as singer "
			+"FROM (SELECT rownum as a,MCODE_ORDER,MCODE,VCODE,CLIP_NAME,SINGER "
				+"from (SELECT MCODE_ORDER,MCODE,VCODE,CLIP_NAME,SINGER FROM view_topdown_soundlist ORDER BY MCODE_ORDER asc)) "
			+"where a between 1+(#{currPage}-1)*#{PageSize} and (#{currPage}-1)*#{PageSize} + #{PageSize}")
	public List<Song> getTopPaging(@Param("currPage") int currPage, @Param("PageSize") int PageSize);
		
	@Select("SELECT a as numRow,MCODE_ORDER as mcodeOrder,MCODE as mcode,VCODE as vcode,CLIP_NAME as clip_name,SINGER as singer "
			+"FROM (SELECT rownum as a,MCODE_ORDER,MCODE,VCODE,CLIP_NAME,SINGER "
				+"from (SELECT MCODE_ORDER,MCODE,VCODE,CLIP_NAME,SINGER FROM view_new_soundlist ORDER BY MCODE_ORDER asc)) "
			+"where a between 1+(#{currPage}-1)*#{PageSize} and (#{currPage}-1)*#{PageSize} + #{PageSize}")
	public List<Song> getNewPaging(@Param("currPage") int currPage, @Param("PageSize") int PageSize);
	
	@Select("SELECT a as numRow,MCODE as mcode,VCODE as vcode,CLIP_NAME as clip_name,SINGER as singer "
			+"FROM (SELECT rownum as a,MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
				+"from (SELECT MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
					+"from CRBT.v_crbt_soundmaster_user WHERE MENU_NO = #{type} AND DBSTS='A' AND STATUS_FLAG='6' AND SVC_TYPE=0 "
						+"AND (CP_NUM=101 OR CP_NUM=341 OR CH_NUM=113) ORDER BY C_ORDER DESC, ONSERVICE_DATE DESC)) "			
					+"where a between 1+(#{currPage}-1)*#{PageSize} and (#{currPage}-1)*#{PageSize} + #{PageSize}")
	public List<Song> getGenrePaging(@Param("currPage") int currPage, @Param("PageSize") int PageSize, @Param("type") int type);
	
	@Select("SELECT a as numRow,MCODE as mcode,VCODE as vcode,CLIP_NAME as clip_name,SINGER as singer "
			+"FROM (SELECT rownum as a,MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
				+"from (SELECT MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
					+"from CRBT.v_crbt_soundmaster_user WHERE DBSTS='A' AND STATUS_FLAG='6' AND svc_type not in (5,9,6,7,8) "
						+"AND (CP_NUM=101 OR CP_NUM=341 OR CH_NUM=113 OR CH_NUM=999)"
						+ "and (Lower(singer) like #{search}||'%' or Lower(clip_name) like #{search}||'%' ) and charge=1 "
						+ "ORDER BY C_ORDER DESC, ONSERVICE_DATE DESC)) "			
					+"where a between 1+(#{currPage}-1)*#{PageSize} and (#{currPage}-1)*#{PageSize} + #{PageSize}")
	public List<Song> getSearchPaging(@Param("currPage") int currPage, @Param("PageSize") int PageSize, @Param("search") String search);
	
	@Select("select count(*) from view_topdown_soundlist")
	public long getTotalTop();
	
	@Select("select count(*) from view_new_soundlist")
	public long getTotalNew();
	
	@Select("select count(*) from v_crbt_soundmaster_user WHERE MENU_NO = #{type} AND DBSTS='A' AND STATUS_FLAG='6' AND SVC_TYPE=0 AND (CP_NUM=101 OR CP_NUM=341 OR CH_NUM=113)")
	public long getTotalGenre(@Param("type") int type);
	
	@Select("Select count(*) from CRBT.v_crbt_soundmaster_user where dbsts='A' and status_flag = 6 and svc_type not in (5,9,6,7,8) "
			+ "and (CP_NUM=101 OR CP_NUM=341 OR CH_NUM=113 OR CH_NUM=999) and (Lower(singer) like #{search}||'%' or Lower(clip_name) like #{search}||'%') and charge=1")
	public long getTotalSearch(@Param("search") String search);
	
	@Select("SELECT a as numRow,MCODE as mcode,VCODE as vcode,CLIP_NAME as clip_name,SINGER as singer "
			+"FROM (SELECT rownum as a,MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
				+"from (SELECT MCODE as MCODE,VCODE as VCODE,CLIP_NAME as CLIP_NAME,SINGER as SINGER "	
					+"from CRBT.v_crbt_soundmaster_user WHERE MENU_NO = #{type} AND DBSTS='A' AND STATUS_FLAG='6' AND SVC_TYPE=0 "
						+"AND (CP_NUM=101 OR CP_NUM=341 OR CH_NUM=113) ORDER BY C_ORDER DESC, ONSERVICE_DATE DESC)) "			
					+"where rownum <= 4")
	public List<Song> getSongGenre(@Param("type") int type);
	
	@Select("select value from v_crbt_refval where ref_no='3' and DBSTS='A' and refval_no=#{type}")
	public String selectGenreName(@Param("type") int type);
	
	@Select("select MCODE, VCODE, SINGER, CLIP_NAME from v_crbt_soundmaster where mcode=#{mcode} and DBSTS='A' and STATUS_FLAG='6' AND SVC_TYPE=0")
	public Song getSongMaster(@Param("mcode") String mcode);
}
