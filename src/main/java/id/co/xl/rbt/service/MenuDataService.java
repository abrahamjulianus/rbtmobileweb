package id.co.xl.rbt.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import id.co.xl.rbt.model.MenuData;
import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.mybatis.mapper.MenuDataMapper;
import id.co.xl.rbt.mybatis.mapper.SongMapper;

@Service
public class MenuDataService {
	private static final Logger logger = LoggerFactory.getLogger(MenuDataService.class);
	
	@Autowired
	MenuDataMapper menuDataMapper;
	
	@Autowired
	SongMapper songMapper;
	
	private List<MenuData> getValueMenuDetail(String value){	
		List<MenuData> detail = menuDataMapper.selectMenuDetail(value);
		
		for(int i=0;i<detail.size();i++){
			Song songmaster = songMapper.getSongMaster(detail.get(i).getDetailMcode());
			
			detail.get(i).setDetailVcode(songmaster.getVcode());
			detail.get(i).setDetailArtist(songmaster.getSinger());
			detail.get(i).setDetailTitle(songmaster.getClip_name());
			detail.get(i).setDetailArtist_short(Validator.validateLength(songmaster.getSinger(), 15));
			detail.get(i).setDetailTitle_short(Validator.validateLength(songmaster.getClip_name(), 15));
			
			detail.get(i).setPathSong(Validator.getWebSoundPath(songmaster.getVcode()));
			detail.get(i).setPathImg(Validator.getWebImgPath(songmaster.getVcode()));
		}
		
		return detail;
	}		
	
	@Cacheable("ListSong")
	public List<MenuData> getMenuDetail(String value){		
		return getValueMenuDetail(value);
	}
	
	private List<MenuData> getValueInfopemenang(String value){		
		List<MenuData> detail = new ArrayList<MenuData>();
		int intID = Integer.parseInt(value);	
		long total = menuDataMapper.getTotaldata(intID);
		if(total <=0){
			logger.info("total getValueInfopemenang="+total);
			MenuData setval = new MenuData();
			setval.setDetailName("RBT");
			setval.setDetailDesc("Selamat kepada semua pemenang program RBT berhadiah. Terus pakai RBT dan raih kejutannya!");
			setval.setDetailImg("/mobileweb/img/rbtpemenang.png");
			
			detail.add(0,setval);			
		}else{
			detail = menuDataMapper.selectMenuDetail(value);
		}		
						
		return detail;
	}
	
	@Cacheable("InfoPemenang")
	public List<MenuData> getMenuInfopemenang(String value){		
		return getValueInfopemenang(value);
	}
	
	private List<MenuData> getListMenuPaging(int currPage, int PageSize, String id){
		int intID = Integer.parseInt(id);	
		List<MenuData> listsong = menuDataMapper.getListMenuPaging(currPage, PageSize, intID);
				
		for(int i=0;i<listsong.size();i++){
			Song songmaster = songMapper.getSongMaster(listsong.get(i).getDetailMcode());
			
			listsong.get(i).setDetailVcode(songmaster.getVcode());
			listsong.get(i).setDetailArtist(songmaster.getSinger());
			listsong.get(i).setDetailTitle(songmaster.getClip_name());
			listsong.get(i).setDetailArtist_short(Validator.validateLength(songmaster.getSinger(), 15));
			listsong.get(i).setDetailTitle_short(Validator.validateLength(songmaster.getClip_name(), 15));
			
			listsong.get(i).setPathSong(Validator.getWebSoundPath(songmaster.getVcode()));
			listsong.get(i).setPathImg(Validator.getWebImgPath(songmaster.getVcode()));
		}
		
		return listsong;
	}
	
	@Cacheable("ListmenuPageable")
	public Page<MenuData> selectListMenuPageable(String id, Pageable pageable){
		int pageSize = pageable.getPageSize();
		int pageNumber = pageable.getPageNumber();
		if(pageable.getPageNumber()<=0){
			pageNumber = 1;
		}else{
			pageNumber = pageNumber+1;/**/
		}
		
		Page<MenuData> pagesong = null;
		int intID = Integer.parseInt(id);	
		long total = menuDataMapper.getTotaldata(intID);
		if(total <=0){
			logger.info("total selectListMenuPageable="+total);
		}else{
			pagesong = new PageImpl<MenuData>(getListMenuPaging(pageNumber, pageSize, id), pageable, total);
		}
		return pagesong;			
	}
	
	private List<MenuData> getValueFAQ(String value){		
		List<MenuData> detail = new ArrayList<MenuData>();
		int intID = Integer.parseInt(value);	
		long total = menuDataMapper.getTotaldata(intID);
		if(total <=0){
			logger.info("total getValueFAQ="+total);
			MenuData setval = new MenuData();
			setval.setDetailName("FAQ RBT");
			setval.setDetailDesc("/addon/FAQ/faq.html");
			setval.setDetailImg("/mobileweb/img/rbtpemenang.png");
			
			detail.add(0,setval);			
		}else{
			detail = menuDataMapper.selectMenuDetail(value);
		}		
						
		return detail;
	}
	
	@Cacheable("FAQ")
	public List<MenuData> getMenuFAQ(String value){		
		return getValueFAQ(value);
	}
}