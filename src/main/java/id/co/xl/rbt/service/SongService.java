package id.co.xl.rbt.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import id.co.xl.rbt.model.Song;
import id.co.xl.rbt.mybatis.mapper.SongMapper;

@Service
public class SongService {
	private static final Logger logger = LoggerFactory.getLogger(SongService.class);
	
	@Autowired
	SongMapper songMapper;
						
	private List<Song> getTopChart(){	
		List<Song> topsong = songMapper.getTopChart();
		
		for(int i=0;i<topsong.size();i++){			
			topsong.get(i).setPathSong(Validator.getWebSoundPath(topsong.get(i).getVcode()));
			topsong.get(i).setPathImg(Validator.getWebImgPath(topsong.get(i).getVcode()));
			
			topsong.get(i).setSinger_short(Validator.validateLength(topsong.get(i).getSinger(), 15));
			topsong.get(i).setClip_name_short(Validator.validateLength(topsong.get(i).getClip_name(), 15));
		}
		
		return topsong;
	}		
	
	private List<Song> getNewChart(){	
		List<Song> newsong = songMapper.getNewChart();
				
		for(int i=0;i<newsong.size();i++){			
			newsong.get(i).setPathSong(Validator.getWebSoundPath(newsong.get(i).getVcode()));
			newsong.get(i).setPathImg(Validator.getWebImgPath(newsong.get(i).getVcode()));
			
			newsong.get(i).setSinger_short(Validator.validateLength(newsong.get(i).getSinger(), 15));
			newsong.get(i).setClip_name_short(Validator.validateLength(newsong.get(i).getClip_name(), 15));
		}
		
		return newsong;
	}	
	
	private List<Song> getTopPaging(int currPage, int PageSize, String hd){	
		List<Song> topsong = songMapper.getTopPaging(currPage, PageSize);
		
		String head = hd.toUpperCase();
		
		topsong.get(0).setHeader(head);
		
		for(int i=0;i<topsong.size();i++){			
			topsong.get(i).setPathSong(Validator.getWebSoundPath(topsong.get(i).getVcode()));
			topsong.get(i).setPathImg(Validator.getWebImgPath(topsong.get(i).getVcode()));
			
			topsong.get(i).setSinger_short(Validator.validateLength(topsong.get(i).getSinger(), 15));
			topsong.get(i).setClip_name_short(Validator.validateLength(topsong.get(i).getClip_name(), 15));
		}
		
		return topsong;
	}		
	
	private List<Song> getNewPaging(int currPage, int PageSize, String hd){	
		List<Song> newsong = songMapper.getNewPaging(currPage, PageSize);
		
		String head = hd.toUpperCase();
		
		newsong.get(0).setHeader(head);
		
		for(int i=0;i<newsong.size();i++){			
			newsong.get(i).setPathSong(Validator.getWebSoundPath(newsong.get(i).getVcode()));
			newsong.get(i).setPathImg(Validator.getWebImgPath(newsong.get(i).getVcode()));
			
			newsong.get(i).setSinger_short(Validator.validateLength(newsong.get(i).getSinger(), 15));
			newsong.get(i).setClip_name_short(Validator.validateLength(newsong.get(i).getClip_name(), 15));
		}
		
		return newsong;
	}
	
	private List<Song> getGenrePaging(int currPage, int PageSize, String hd){
		int intReffval = Integer.parseInt(hd);	
		List<Song> genresong = songMapper.getGenrePaging(currPage, PageSize, intReffval);
		
		String head = selectGenreName(hd).toUpperCase();

		genresong.get(0).setHeader(head);
		
		for(int i=0;i<genresong.size();i++){
			genresong.get(i).setPathSong(Validator.getWebSoundPath(genresong.get(i).getVcode()));
			genresong.get(i).setPathImg(Validator.getWebImgPath(genresong.get(i).getVcode()));
			
			genresong.get(i).setSinger_short(Validator.validateLength(genresong.get(i).getSinger(), 15));
			genresong.get(i).setClip_name_short(Validator.validateLength(genresong.get(i).getClip_name(), 15));
		}
		
		return genresong;
	}
	
	private List<Song> getSearchPaging(int currPage, int PageSize, String search){
		List<Song> searchsong = songMapper.getSearchPaging(currPage, PageSize, search);
						
		for(int i=0;i<searchsong.size();i++){
			searchsong.get(i).setPathSong(Validator.getWebSoundPath(searchsong.get(i).getVcode()));
			searchsong.get(i).setPathImg(Validator.getWebImgPath(searchsong.get(i).getVcode()));
			
			searchsong.get(i).setSinger_short(Validator.validateLength(searchsong.get(i).getSinger(), 15));
			searchsong.get(i).setClip_name_short(Validator.validateLength(searchsong.get(i).getClip_name(), 15));
		}
		
		return searchsong;
	}
	
	@Cacheable("topSong")
	public List<Song> selectTopChart(){		
		return getTopChart();
	}	
	
	@Cacheable("newSong")
	public List<Song> selectNewChart(){		
		return getNewChart();
	}	
		
		
	@Cacheable("songPageable")
	public Page<Song> selectSongPageable(String hd, Pageable pageable){
		int pageSize = pageable.getPageSize();
		int pageNumber = pageable.getPageNumber();
		if(pageable.getPageNumber()<=0){
			pageNumber = 1;
		}else{
			pageNumber = pageNumber+1;/**/
		}
		
		Page<Song> thissong = null;
		
		if(hd.equals("top")){
			long total = songMapper.getTotalTop();
			if(total <=0){
				logger.info("total topsong="+total);
			}else{
				thissong = new PageImpl<Song>(getTopPaging(pageNumber, pageSize, hd), pageable, total);
			}
		}else if(hd.equals("new")){
			long total = songMapper.getTotalNew();
			if(total <=0){
				logger.info("total newsong="+total);
			}else{
				thissong = new PageImpl<Song>(getNewPaging(pageNumber, pageSize, hd), pageable, total);
			}
		}else{
			int intReffval = Integer.parseInt(hd);	
			long total = songMapper.getTotalGenre(intReffval);
			if(total <=0){
				logger.info("total genresong="+total);
			}else{
				thissong = new PageImpl<Song>(getGenrePaging(pageNumber, pageSize, hd), pageable, total);
			}
		}
		
		return thissong;
	}
	
	private List<Song> getSongGenre(int reffval){	
		List<Song> song = songMapper.getSongGenre(reffval);
		
		for(int i=0;i<song.size();i++){
			song.get(i).setPathSong(Validator.getWebSoundPath(song.get(i).getVcode()));
			song.get(i).setPathImg(Validator.getWebImgPath(song.get(i).getVcode()));
			
			song.get(i).setSinger_short(Validator.validateLength(song.get(i).getSinger(), 15));
			song.get(i).setClip_name_short(Validator.validateLength(song.get(i).getClip_name(), 15));
		}
		
		return song;
	}	
	
	@Cacheable("songDiscover")
	public List<Song> selectSongGenre(String reffVal){		
		int intReffval = Integer.parseInt(reffVal);		
		return getSongGenre(intReffval);			
	}	
	
	@Cacheable("GenreName")
	public String selectGenreName(String reffVal){		
		int intReffval = Integer.parseInt(reffVal);		
		return songMapper.selectGenreName(intReffval);			
	}	
	
	@Cacheable("songSearch")
	public Page<Song> selectSongSearchPageable(String search, Pageable pageable){
		int pageSize = pageable.getPageSize();
		int pageNumber = pageable.getPageNumber();
		if(pageable.getPageNumber()<=0){
			pageNumber = 1;
		}else{
			pageNumber = pageNumber+1;/**/
		}
		
		Page<Song> searchsong = null;
		
		long total = songMapper.getTotalSearch(search);
		if(total <=0){
			logger.info("total search="+total);
		}else{
			searchsong = new PageImpl<Song>(getSearchPaging(pageNumber, pageSize, search), pageable, total);
		}
		
		return searchsong;
				
	}
}