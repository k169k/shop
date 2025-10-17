package com.self.max.mall.order.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("order_inf")
public class Order {

    @TableId(type = IdType.AUTO)
    private String id;
    private String payType;
    private Date createTime;
    private Date updateTime;
    private Date payTime;
    private Date consignTime;
    private Date endTime;
    private String username;
    private String recipients;
    private String recipientsPhone;
    private String recipientsAddress;
    private String payId;
    private Integer totalNum;
    private Integer money;
    private Integer status;
    private Integer payStatus;
    private Integer isDelete;

    @TableField(exist = false)
    private List<String> cartIds;
}
