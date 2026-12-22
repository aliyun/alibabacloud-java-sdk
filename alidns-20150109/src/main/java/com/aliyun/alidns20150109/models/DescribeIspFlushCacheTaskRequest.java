// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheTaskRequest extends TeaModel {
    /**
     * <p>The language of the response. Valid values: zh for Chinese, en for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the cache refresh task to query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static DescribeIspFlushCacheTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheTaskRequest self = new DescribeIspFlushCacheTaskRequest();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheTaskRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeIspFlushCacheTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
