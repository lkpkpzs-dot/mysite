package org.lkp.lkp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.lkp.lkp.dto.ContactDTO;
import org.lkp.lkp.dto.ExperienceDTO;
import org.lkp.lkp.dto.ProfileDTO;
import org.lkp.lkp.dto.SkillDTO;
import org.lkp.lkp.entity.Profile;

import java.util.List;

@Mapper
public interface SiteMapper extends BaseMapper<Profile> {
    ProfileDTO selectProfile();
    void upsertProfile(ProfileDTO dto);
    List<SkillDTO> selectSkills();
    void deleteSkills();
    void insertSkill(SkillDTO dto);
    List<ExperienceDTO> selectExperiences();
    void deleteExperiences();
    void insertExperience(ExperienceDTO dto);
    List<ContactDTO> selectContacts();
    void deleteContacts();
    void insertContact(ContactDTO dto);
}
