package com.lpu.Service;
@Component
public class CollegeService {
	@Autowired
	private CollageDao dao;
	
	public void registerCollage(Collage collage) {
		dao.saveCollage(collage);
	}
}
