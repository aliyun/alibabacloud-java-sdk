// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddosbgp20180720.models;

import com.aliyun.tea.*;

public class DescribeExcpetionCountResponseBody extends TeaModel {
    /**
     * <p>The number of abnormal IP addresses (for example, those in the Black Hole Activated state) among protected assets that are assigned public IP addresses (such as cloud server ECS instances, Server Load Balancer (SLB) instances, and Elastic IP Address (EIP) instances).</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ExceptionIpCount")
    public Integer exceptionIpCount;

    /**
     * <p>The number of Anti-DDoS Origin instances that are about to expire (with a remaining validity period of less than 7 days).</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ExpireTimeCount")
    public Integer expireTimeCount;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>4B45279A-B1BE-5EEE-87CA-58AF4183EA58</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeExcpetionCountResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeExcpetionCountResponseBody self = new DescribeExcpetionCountResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeExcpetionCountResponseBody setExceptionIpCount(Integer exceptionIpCount) {
        this.exceptionIpCount = exceptionIpCount;
        return this;
    }
    public Integer getExceptionIpCount() {
        return this.exceptionIpCount;
    }

    public DescribeExcpetionCountResponseBody setExpireTimeCount(Integer expireTimeCount) {
        this.expireTimeCount = expireTimeCount;
        return this;
    }
    public Integer getExpireTimeCount() {
        return this.expireTimeCount;
    }

    public DescribeExcpetionCountResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
