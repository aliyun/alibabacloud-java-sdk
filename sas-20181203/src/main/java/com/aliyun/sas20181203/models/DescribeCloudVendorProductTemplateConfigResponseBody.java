// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCloudVendorProductTemplateConfigResponseBody extends TeaModel {
    /**
     * <p>The template configurations. This parameter is a JSON struct that contains the following fields:</p>
     * <ul>
     * <li><strong>vendors</strong>: The collection of vendor template configurations.<ul>
     * <li><strong>vendorType</strong>: The vendor ID. The value is <strong>100</strong> for <strong>CHAITIN</strong>, <strong>101</strong> for <strong>FORTINET</strong>, and <strong>102</strong> for <strong>THREATBOOK</strong>.</li>
     * <li><strong>vendor</strong>: The vendor. Valid values: <strong>CHAITIN</strong>, <strong>FORTINET</strong>, and <strong>THREATBOOK</strong>.</li>
     * <li><strong>displayName</strong>: The display name. Valid values: <strong>Chaitin</strong>, <strong>Fortinet</strong>, and <strong>Threatbook</strong>.</li>
     * <li><strong>products</strong>: The list of template configurations. This parameter is a JSON struct that contains the following fields:<ul>
     * <li><strong>product</strong>: The product code. The value is <strong>webFirewall</strong> when <strong>vendor</strong> is <strong>CHAITIN</strong>, <strong>fortigate</strong> when <strong>vendor</strong> is <strong>FORTINET</strong>, and <strong>threatIntelligence</strong> when <strong>vendor</strong> is <strong>THREATBOOK</strong>.</li>
     * <li><strong>displayName</strong>: The product display name. The value is <strong>WAF</strong> when <strong>vendor</strong> is <strong>CHAITIN</strong>, <strong>FortiGate Firewall</strong> when <strong>vendor</strong> is <strong>FORTINET</strong>, and <strong>Threat Intelligence API</strong> when <strong>vendor</strong> is <strong>THREATBOOK</strong>.</li>
     * <li><strong>description</strong>: The URL of the technical support documentation for the product.</li>
     * <li><strong>backendConfig</strong>: The list of API field mapping rules. This parameter is a JSON struct that contains the following fields:<ul>
     * <li><strong>apiParams</strong>: The API field mapping rules. This parameter is a map structure where the key is the backend field mapping key submitted. The value is a JSON struct that contains the following fields:<ul>
     * <li><strong>field</strong>: The property key.</li>
     * <li><strong>format</strong>: The type of the property value. Valid values: <strong>text</strong> and <strong>json</strong>.</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li><strong>fields</strong>: The fields to be populated in the template. This parameter is a JSON struct that contains the following fields:<ul>
     * <li><strong>displayName</strong>: The display name of the field.<ul>
     * <li><strong>editable</strong>: Specifies whether the field can be modified. Valid values: <strong>true</strong> and <strong>false</strong>. A value of <strong>true</strong> indicates that the field can be modified, and a value of <strong>false</strong> indicates that the field cannot be modified.</li>
     * <li><strong>fieldType</strong>: The type of the field value. Valid values: <strong>text</strong> and <strong>password</strong>.</li>
     * <li><strong>required</strong>: Specifies whether the field is required. Valid values: <strong>true</strong> and <strong>false</strong>. A value of <strong>true</strong> indicates that the field is required, and a value of <strong>false</strong> indicates that the field is optional.</li>
     * <li><strong>fieldId</strong>: The field key.</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;vendors&quot;:[{&quot;vendorType&quot;:100,&quot;vendor&quot;:&quot;CHAITIN&quot;,&quot;displayName&quot;:&quot;Chaitin&quot;,&quot;products&quot;:[{&quot;product&quot;:&quot;webFirewall&quot;,&quot;displayName&quot;:&quot;WAF&quot;,&quot;backendConfig&quot;:{&quot;apiParams&quot;:{&quot;SecretKey&quot;:{&quot;field&quot;:&quot;apiToken&quot;,&quot;format&quot;:&quot;text&quot;},&quot;SecretId&quot;:{&quot;field&quot;:&quot;endpoint&quot;,&quot;format&quot;:&quot;text&quot;},&quot;Vendor&quot;:{&quot;field&quot;:&quot;vendor&quot;,&quot;format&quot;:&quot;text&quot;},&quot;CtdrCloudUserId&quot;:{&quot;field&quot;:&quot;ctdrCloudUserId&quot;,&quot;format&quot;:&quot;text&quot;},&quot;ExtendInfo&quot;:{&quot;format&quot;:&quot;json&quot;,&quot;fields&quot;:[&quot;product&quot;,&quot;remark&quot;]}}},&quot;description&quot;:&quot;<a href="https://docs.waf-ce.chaitin.cn/%E6%9B%B4%E5%A4%9A%E6%8A%80%E6%9C%AF%E6%96%87%E6%A1%A3/OPENAPI%5C%22,%5C%22fields%5C%22:%5B%7B%5C%22displayName%5C%22:%5C%22Endpoint%5C%22,%5C%22fieldType%5C%22:%5C%22text%5C%22,%5C%22prompt%5C%22:%5C%22Enter">https://docs.waf-ce.chaitin.cn/%E6%9B%B4%E5%A4%9A%E6%8A%80%E6%9C%AF%E6%96%87%E6%A1%A3/OPENAPI\\&quot;,\\&quot;fields\\&quot;:[{\\&quot;displayName\\&quot;:\\&quot;Endpoint\\&quot;,\\&quot;fieldType\\&quot;:\\&quot;text\\&quot;,\\&quot;prompt\\&quot;:\\&quot;Enter</a> an endpoint that is in the IP address:Port number format.&quot;,&quot;required&quot;:true,&quot;fieldId&quot;:&quot;endpoint&quot;},{&quot;displayName&quot;:&quot;API Token&quot;,&quot;fieldType&quot;:&quot;password&quot;,&quot;required&quot;:true,&quot;fieldId&quot;:&quot;apiToken&quot;},{&quot;displayName&quot;:&quot;‌Device Name‌ (The cloud_user_id field in the device connection logs will uniquely identify the device)&quot;,&quot;fieldType&quot;:&quot;text&quot;,&quot;required&quot;:true,&quot;fieldId&quot;:&quot;ctdrCloudUserId&quot;},{&quot;displayName&quot;:&quot;Remark&quot;,&quot;fieldType&quot;:&quot;text&quot;,&quot;required&quot;:false,&quot;fieldId&quot;:&quot;remark&quot;}]}]}]}</p>
     */
    @NameInMap("Data")
    public String data;

    /**
     * <p>The ID of the request. The ID is a unique identifier generated by Alibaba Cloud for the request and can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>CD380235-A0B8-540D-A0D5-D6288446****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeCloudVendorProductTemplateConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCloudVendorProductTemplateConfigResponseBody self = new DescribeCloudVendorProductTemplateConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCloudVendorProductTemplateConfigResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public DescribeCloudVendorProductTemplateConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
