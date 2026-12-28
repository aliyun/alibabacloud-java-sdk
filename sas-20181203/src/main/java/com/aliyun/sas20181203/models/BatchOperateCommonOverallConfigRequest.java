// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class BatchOperateCommonOverallConfigRequest extends TeaModel {
    /**
     * <p>The switch status. Valid values:</p>
     * <ul>
     * <li><strong>on</strong>: Enabled.</li>
     * <li><strong>off</strong>: Disabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The configuration type. Valid values:</p>
     * <ul>
     * <li><strong>kdump_switch</strong>: Proactive defense optimization experience.</li>
     * <li><strong>threat_detect</strong>: Adaptive threat detection capability.</li>
     * <li><strong>suspicious_aggregation</strong>: associate alerting.</li>
     * <li><strong>alidetect</strong>: File detection.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_38857</strong>: High-risk operations executed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50858</strong>: High-risk operations executed by Linux web services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50859</strong>: Suspicious operations executed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50862</strong>: Advanced protection for Linux Cloud Assistant.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50867</strong>: Malicious files implanted in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50868</strong>: Suspicious files implanted in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_64025</strong>: Commands executed by Linux entry services [Enhanced pattern].</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51229</strong>: High-risk operations executed by Windows browser services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51230</strong>: Suspicious operations executed by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51232</strong>: High-risk operations executed by Windows system processes.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51233</strong>: High-risk operations executed by Windows Java services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51234</strong>: High-risk operations executed by Windows Office components.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51235</strong>: High-risk operations executed by Windows web services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52820</strong>: Malicious files implanted in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52826</strong>: High-risk operations executed by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_55251</strong>: High-risk operations executed by Windows database services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_63725</strong>: Suspicious scripts or binary files implanted by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_3277</strong>: Startup of suspicious Linux processes.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50983</strong>: Linux command obfuscation.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51200</strong>: Malicious files downloaded and executed via Linux command line.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_71131</strong>: Suspicious behavior sequences executed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51225</strong>: High-risk commands executed by Windows PowerShell.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51226</strong>: Suspicious commands executed by Windows PowerShell.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52821</strong>: Startup of suspicious Windows processes.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57242</strong>: Execution of malicious commands in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57340</strong>: Malicious files downloaded and executed via Windows command line.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_39659</strong>: Protection of sensitive Windows registry keys.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52816</strong>: High-risk account manipulation behaviors in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54365</strong>: Creation of service auto-start items in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54366</strong>: Creation of high-risk auto-start items in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54367</strong>: Creation of scheduled node auto-start items in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54368</strong>: Creation of registry auto-start items in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54369</strong>: Creation of WMI auto-start items in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50869</strong>: Unauthorized execution of high-risk commands in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53272</strong>: Privilege escalation by exploiting kernel vulnerabilities in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54395</strong>: Unauthorized reading and writing of sensitive files in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57897</strong>: Suspected privilege escalation behaviors in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52825</strong>: Unauthorized execution of high-risk commands in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_5507</strong>: Malicious drivers in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50876</strong>: Evasion of security software in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53168</strong>: Process debugging in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54699</strong>: Dynamic-link library hijacking in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_62981</strong>: Bypassing of security monitoring in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52815</strong>: Loading of high-risk drivers in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52823</strong>: Execution of high-risk ARK tools in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54373</strong>: Evasion of security software in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54374</strong>: Clearing of intrusion traces in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54265</strong>: PAM module hijacking in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54953</strong>: HashDump attacks in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54383</strong>: Credential theft by Mimikatz in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54384</strong>: HashDump attacks in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50861</strong>: Information probing in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52818</strong>: Information probing in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54034</strong>: Internal network scanning in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51228</strong>: High-risk lateral movement tools in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50870</strong>: Reverse shells in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50873</strong>: Command execution by web shells.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51236</strong>: Reverse shells in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50877</strong>: Malicious program communication in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50884</strong>: Suspicious worm script behaviors in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50885</strong>: Malicious script behaviors in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51201</strong>: Ransom virus in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51202</strong>: Suspicious ransomware behaviors in Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52827</strong>: Ransom virus in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52828</strong>: Suspicious ransomware behaviors in Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52829</strong>: Windows delete system backup behavior.</li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TypeList")
    public java.util.List<String> typeList;

    public static BatchOperateCommonOverallConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchOperateCommonOverallConfigRequest self = new BatchOperateCommonOverallConfigRequest();
        return TeaModel.build(map, self);
    }

    public BatchOperateCommonOverallConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public BatchOperateCommonOverallConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public BatchOperateCommonOverallConfigRequest setTypeList(java.util.List<String> typeList) {
        this.typeList = typeList;
        return this;
    }
    public java.util.List<String> getTypeList() {
        return this.typeList;
    }

}
