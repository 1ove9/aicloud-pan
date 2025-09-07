package net.xdclass.mapper;

import net.xdclass.model.ShareFileDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

public interface ShareFileMapper extends BaseMapper<ShareFileDO> {

    void insertBatch(List<ShareFileDO> shareFileDOS);
}
