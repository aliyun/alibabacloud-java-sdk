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
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The configuration type. Valid values:</p>
     * <ul>
     * <li><strong>kdump_switch</strong>: Proactive defense optimization.</li>
     * <li><strong>threat_detect</strong>: Adaptive threat detection.</li>
     * <li><strong>suspicious_aggregation</strong>: Associate alerting.</li>
     * <li><strong>alidetect</strong>: File detection.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_38857</strong>: High-risk operations performed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50858</strong>: High-risk operations performed by Linux web services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50859</strong>: Suspicious operations performed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50862</strong>: Advanced protection for Cloud Assistant on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50867</strong>: Malicious file implantation on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50868</strong>: Suspicious file implantation on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_64025</strong>: Command execution by Linux entry services [Enhanced pattern].</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51229</strong>: High-risk operations performed by Windows browser services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51230</strong>: Suspicious operations performed by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51232</strong>: High-risk operations performed by Windows system processes.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51233</strong>: High-risk operations performed by Windows Java services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51234</strong>: High-risk operations performed by Windows Office components.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51235</strong>: High-risk operations performed by Windows web services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52820</strong>: Malicious file implantation on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52826</strong>: High-risk operations performed by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_55251</strong>: High-risk operations performed by Windows database services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_63725</strong>: Suspicious script or binary file implantation by Windows entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_3277</strong>: Suspicious process startup on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50983</strong>: Command obfuscation on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51200</strong>: Downloading and running malicious files via the Linux command line.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_71131</strong>: Suspicious behavior sequences performed by Linux entry services.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51225</strong>: High-risk commands executed by Windows PowerShell.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51226</strong>: Suspicious commands executed by Windows PowerShell.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52821</strong>: Suspicious process startup on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57242</strong>: Malicious command execution on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57340</strong>: Downloading and running malicious files via the Windows command line.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_39659</strong>: Protection of sensitive registry keys on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52816</strong>: High-risk account manipulation on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54365</strong>: Creation of service auto-start items on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54366</strong>: Creation of high-risk auto-start items on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54367</strong>: Creation of scheduled node auto-start items on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54368</strong>: Creation of registry auto-start items on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54369</strong>: Creation of WMI auto-start items on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50869</strong>: Unauthorized execution of high-risk commands on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53272</strong>: Privilege escalation by exploiting kernel vulnerabilities on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54395</strong>: Unauthorized reading and writing of sensitive files on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_57897</strong>: Suspected privilege escalation on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52825</strong>: Unauthorized execution of high-risk commands on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_5507</strong>: Malicious drivers on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50876</strong>: Bypassing security software on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_53168</strong>: Process debugging on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54699</strong>: Dynamic-link library hijacking on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_62981</strong>: Bypassing security monitoring on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52815</strong>: Loading of high-risk drivers on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52823</strong>: Running of high-risk ARK tools on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54373</strong>: Bypassing security software on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54374</strong>: Clearing of intrusion traces on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54265</strong>: PAM module hijacking on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54953</strong>: HashDump attacks on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54383</strong>: Credential theft by Mimikatz on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54384</strong>: HashDump attacks on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50861</strong>: Information probing on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52818</strong>: Information probing on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_54034</strong>: Internal network scanning on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51228</strong>: High-risk lateral movement tools on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50870</strong>: Reverse shells on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50873</strong>: Command execution by web shells.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51236</strong>: Reverse shells on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50877</strong>: Malicious program communication on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50884</strong>: Suspicious worm script behavior on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_50885</strong>: Malicious script behavior on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51201</strong>: Ransomware virus on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_51202</strong>: Suspicious ransomware behavior on Linux.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52827</strong>: Ransomware virus on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52828</strong>: Suspicious ransomware behavior on Windows.</li>
     * <li><strong>USER-ENABLE-SWITCH-TYPE_52829</strong>: Delete system backups on Windows.</li>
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
