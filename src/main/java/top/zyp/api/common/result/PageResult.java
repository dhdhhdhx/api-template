package top.zyp.api.common.result;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 分页响应结果
 *
 * @author mqxu
 */
@Data
@Accessors(chain = true)
public class PageResult<T> {
    /**
     * 数据列表
     */
    private List<T> records;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 构造方法
     */
    public PageResult() {
    }

    /**
     * 构造方法
     */
    public PageResult(List<T> records, Long total) {
        this.records = records;
        this.total = total;
    }
}