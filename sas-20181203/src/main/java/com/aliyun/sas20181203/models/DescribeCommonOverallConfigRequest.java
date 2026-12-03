// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCommonOverallConfigRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>1766185894104675</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The IP address of the access source.</p>
     * 
     * <strong>example:</strong>
     * <p>59.61.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>The configuration type. Valid values:</p>
     * <ul>
     * <li><strong>kdump_switch</strong>: Proactive defense experience optimization</li>
     * <li><strong>threat_detect</strong>: Adaptive threat detection</li>
     * <li><strong>suspicious_aggregation</strong>: Alerting associate</li>
     * <li><strong>alidetect</strong>: File detection</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_3277</strong>: Suspicious process startup</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_5507</strong>: Malicious driver</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_38857</strong>: High-risk operations executed by entry services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50858</strong>: High-risk operations executed by web services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50859</strong>: Suspicious operations executed by entry services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50861</strong>: Information probing</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50862</strong>: Cloud Assistant advanced protection</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50867</strong>: Malicious file implantation</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50868</strong>: Suspicious file implantation</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50869</strong>: Unauthorized execution of high-risk commands</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50870</strong>: Reverse shell</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50873</strong>: WebShell command execution</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50876</strong>: Evasion of security software</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50877</strong>: Malicious program communication</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50884</strong>: Suspicious worm script behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50885</strong>: Malicious script behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50983</strong>: Obfuscation command</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51200</strong>: Command line download and execution of malicious files</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51201</strong>: Ransomware virus</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51202</strong>: Suspicious ransomware behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53168</strong>: Process debugging</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53272</strong>: Privilege escalation by exploiting kernel vulnerabilities</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54034</strong>: Internal network scanning</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54265</strong>: PAM module hijacking</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54395</strong>: Unauthorized read and write of sensitive files</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54699</strong>: Dynamic-link library hijacking</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54953</strong>: HashDump attack</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57897</strong>: Suspected privilege escalation behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_62981</strong>: Bypassing security monitoring</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_64025</strong>: Command execution by entry services [enhanced pattern]</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_39659</strong>: Sensitive registry key protection</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51225</strong>: High-risk command execution by PowerShell</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51226</strong>: Suspicious command execution by PowerShell</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51228</strong>: High-risk lateral movement tool</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51229</strong>: High-risk operations executed by browser services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51230</strong>: Suspicious operations executed by entry services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51232</strong>: High-risk operations executed by system processes</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51233</strong>: High-risk operations executed by Java services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51234</strong>: High-risk operations executed by Office components</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51235</strong>: High-risk operations executed by web services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51236</strong>: Reverse shell</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52815</strong>: High-risk driver loading</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52816</strong>: High-risk account manipulation behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52818</strong>: Information probing</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52820</strong>: Malicious file implantation</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52821</strong>: Suspicious process startup</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52823</strong>: Execution of high-risk ARK tools</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52825</strong>: Unauthorized execution of high-risk commands</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52826</strong>: High-risk operations executed by entry services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52827</strong>: Ransomware virus</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52828</strong>: Suspicious ransomware behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52829</strong>: System backup delete behavior</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54168</strong>: LSA security authority service protection</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54365</strong>: Creation of service auto-start items</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54366</strong>: Creation of high-risk auto-start items</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54367</strong>: Creation of scheduled node auto-start items</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54368</strong>: Creation of registry auto-start items</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54369</strong>: Creation of WMI auto-start items</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54373</strong>: Evasion of security software</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54374</strong>: Intrusion trace cleanup</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54384</strong>: HashDump attack</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_55251</strong>: High-risk operations executed by database services</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57242</strong>: Malicious command execution</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57340</strong>: Command line download and execution of malicious files</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_62357</strong>: Cloud Assistant service information probing</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_63725</strong>: Suspicious script or binary file implantation by entry services</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>kdump_switch</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeCommonOverallConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCommonOverallConfigRequest self = new DescribeCommonOverallConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCommonOverallConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeCommonOverallConfigRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public DescribeCommonOverallConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
