// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleCodeConfigResponseBody extends TeaModel {
    /**
     * <p>The specific configurations of region codes, represented as a string converted from a JSON array. Each element in the JSON array represents a type of region code and contains the following fields:</p>
     * <ul>
     * <li><p><strong>code</strong>: Integer | The type of the region code. Valid values: <strong>0</strong> (region codes for regions inside the Chinese mainland) and <strong>1</strong> (region codes for regions outside the Chinese mainland).</p>
     * </li>
     * <li><p><strong>name</strong>: String | All region codes of this type. Multiple region codes are separated by commas (,). For more information about the specific meanings of region codes, see the descriptions below the <strong>Response parameters</strong> table.</p>
     * </li>
     * <li><p><strong>env</strong>: String | Indicates whether the region code is available. Valid values: <strong>online</strong> (available) and <strong>offline</strong> (unavailable).</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;code&quot;:0,&quot;name&quot;:&quot;310000,530000,150000,110000,TW_01,220000,510000,120000,640000,340000,370000,140000,440000,450000,650000,320000,360000,130000,410000,330000,460000,420000,430000,MO_01,620000,350000,540000,520000,210000,500000,610000,630000,HK_01,230000&quot;,&quot;env&quot;:&quot;online&quot;}]</p>
     */
    @NameInMap("CodeConfigs")
    public String codeConfigs;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BE3911B8-9D96-5B39-8875-503BBC9DA4BF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeProtectionModuleCodeConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleCodeConfigResponseBody self = new DescribeProtectionModuleCodeConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleCodeConfigResponseBody setCodeConfigs(String codeConfigs) {
        this.codeConfigs = codeConfigs;
        return this;
    }
    public String getCodeConfigs() {
        return this.codeConfigs;
    }

    public DescribeProtectionModuleCodeConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
