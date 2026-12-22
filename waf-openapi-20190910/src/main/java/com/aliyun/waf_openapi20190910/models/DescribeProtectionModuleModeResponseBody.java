// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleModeResponseBody extends TeaModel {
    /**
     * <p>The current protection pattern used by the protection module. The valid values and meanings of this parameter vary based on the <strong>DefenseType</strong> request parameter.</p>
     * <ul>
     * <li><p>If <strong>DefenseType</strong> is set to <strong>waf</strong> (the rule protection engine), valid values of <strong>Mode</strong>:</p>
     * <ul>
     * <li><strong>0</strong>: Block Mode.</li>
     * <li><strong>1</strong>: alert mode.</li>
     * </ul>
     * </li>
     * <li><p>If <strong>DefenseType</strong> is set to <strong>dld</strong> (the deep learning engine), valid values of <strong>Mode</strong>:</p>
     * <ul>
     * <li><strong>0</strong>: alert mode.</li>
     * <li><strong>1</strong>: Block Mode.</li>
     * </ul>
     * </li>
     * <li><p>If <strong>DefenseType</strong> is set to <strong>ac_cc</strong> (HTTP flood protection), valid values of <strong>Mode</strong>:</p>
     * <ul>
     * <li><strong>0</strong>: protection mode.</li>
     * <li><strong>1</strong>: protection-emergency mode.</li>
     * </ul>
     * </li>
     * <li><p>If <strong>DefenseType</strong> is set to <strong>antifraud</strong> (data risk control), valid values of <strong>Mode</strong>:</p>
     * <ul>
     * <li><strong>0</strong>: alert mode.</li>
     * <li><strong>1</strong>: Block Mode.</li>
     * <li><strong>2</strong>: strict Block Mode.</li>
     * </ul>
     * </li>
     * <li><p>If <strong>DefenseType</strong> is set to <strong>normalized</strong> (proactive defense), valid values of <strong>Mode</strong>:</p>
     * <ul>
     * <li><strong>0</strong>: alert mode.</li>
     * <li><strong>1</strong>: Block Mode.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Mode")
    public Integer mode;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>DE14845A-F46F-59BE-B8F7-6ED7A787D213</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeProtectionModuleModeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleModeResponseBody self = new DescribeProtectionModuleModeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleModeResponseBody setMode(Integer mode) {
        this.mode = mode;
        return this;
    }
    public Integer getMode() {
        return this.mode;
    }

    public DescribeProtectionModuleModeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
