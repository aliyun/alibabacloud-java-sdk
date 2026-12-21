// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetVendorModulesPermissionRequest extends TeaModel {
    /**
     * <p>The cloud provider identifier. Required. The value is validated against the provider enumeration in a case-insensitive manner. If the value is invalid, the error code -101 (InvalidParameter) is returned. Valid values:</p>
     * <ul>
     * <li><strong>ALIYUN</strong>: Alibaba Cloud</li>
     * <li><strong>OUT</strong>: Off-cloud</li>
     * <li><strong>IDC</strong>: IDC</li>
     * <li><strong>Tencent</strong>: Tencent Cloud</li>
     * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud</li>
     * <li><strong>Azure</strong>: Microsoft Azure</li>
     * <li><strong>IMPORT</strong>: Import</li>
     * <li><strong>AWS</strong>: AWS</li>
     * <li><strong>TRIPARTITE</strong>: Third-party</li>
     * <li><strong>SAE</strong>: SAE</li>
     * <li><strong>PAI</strong>: PAI</li>
     * <li><strong>FLINK</strong>: FLINK</li>
     * <li><strong>CHAITIN</strong>: Chaitin Technology</li>
     * <li><strong>FORTINET</strong>: Fortinet</li>
     * <li><strong>THREATBOOK</strong>: ThreatBook</li>
     * <li><strong>APACHE</strong>: APACHE</li>
     * <li><strong>AWS_S3</strong>: AWS_S3</li>
     * <li><strong>SALESFORCE</strong>: SALESFORCE</li>
     * <li><strong>LARK</strong>: LARK</li>
     * <li><strong>AKAMAI</strong>: AKAMAI</li>
     * <li><strong>SERVICENOW</strong>: SERVICENOW</li>
     * <li><strong>ATLASSIAN</strong>: ATLASSIAN</li>
     * <li><strong>AZURE_BLOB</strong>: AZURE_BLOB</li>
     * <li><strong>WIZ</strong>: Wiz</li>
     * <li><strong>CROWDSTRIKE</strong>: CROWDSTRIKE</li>
     * <li><strong>OPENCTI</strong>: OPENCTI</li>
     * <li><strong>ECD</strong>: WUYING Workspace</li>
     * <li><strong>WUYING_WORKSTATION_JVS_CLAW</strong>: WUYING Workstation</li>
     * <li><strong>BM_LINGJUN</strong>: Lingjun</li>
     * <li><strong>SASE_EDR</strong>: SASE_EDR</li>
     * <li><strong>ACS</strong>: ACS</li>
     * <li><strong>VOLCENGINE</strong>: Volcengine</li>
     * <li><strong>RDS_CUSTOM</strong>: Semi-managed RDS</li>
     * <li><strong>google</strong>: Google Cloud</li>
     * <li><strong>StateCloud</strong>: e-Surfing Cloud</li>
     * <li><strong>BaiduCloud</strong>: Baidu AI Cloud</li>
     * <li><strong>UCloud</strong>: UCloud</li>
     * <li><strong>KingsoftCloud</strong>: Kingsoft Cloud</li>
     * <li><strong>OracleCloud</strong>: Oracle Cloud</li>
     * <li><strong>ALIYUN_ENS</strong>: Alibaba Cloud ENS</li>
     * <li><strong>Dify</strong>: Dify</li>
     * <li><strong>Bailian</strong>: Bailian</li>
     * <li><strong>PAIAgent</strong>: PAIAgent</li>
     * <li><strong>VolcanoCloud</strong>: VolcanoCloud</li>
     * <li><strong>OpenClaw</strong>: OpenClaw</li>
     * <li><strong>AgentRun</strong>: AgentRun
     * Permission data is returned only for providers configured in the server-side permission configuration for multi-cloud authorization scenarios. For other valid values, the Data parameter is empty.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>google</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static GetVendorModulesPermissionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVendorModulesPermissionRequest self = new GetVendorModulesPermissionRequest();
        return TeaModel.build(map, self);
    }

    public GetVendorModulesPermissionRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
