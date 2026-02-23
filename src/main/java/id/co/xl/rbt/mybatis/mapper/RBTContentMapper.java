package id.co.xl.rbt.mybatis.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Qualifier;

import id.co.xl.rbt.model.Song;

@Qualifier("dsCrbt")
@Mapper
public interface RBTContentMapper {
	@Select("select mcode, vcode, clip_name, singer "
			+ "from v_crbt_soundmaster "
			+ "where dbsts='A' and status_flag='6' and rownum < 10")
	public List<Song> selectSampleAllActiveRBTContent();
	
	@Select("select 1 from dual")
	public int selectTest();
}
