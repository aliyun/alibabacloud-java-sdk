// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleStatusResponseBody extends TeaModel {
    /**
     * <p>The enabling status of the protection feature module. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: The feature module is disabled.</li>
     * <li><strong>1</strong>: The feature module is enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ModuleStatus")
    public Integer moduleStatus;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeProtectionModuleStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleStatusResponseBody self = new DescribeProtectionModuleStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleStatusResponseBody setModuleStatus(Integer moduleStatus) {
        this.moduleStatus = moduleStatus;
        return this;
    }
    public Integer getModuleStatus() {
        return this.moduleStatus;
    }

    public DescribeProtectionModuleStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
