package top.zyp.api.module.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import top.zyp.api.module.user.model.entity.UserEntity;

/**
 * 用户 Mapper
 *
 * @author zyp
 */
@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {

}