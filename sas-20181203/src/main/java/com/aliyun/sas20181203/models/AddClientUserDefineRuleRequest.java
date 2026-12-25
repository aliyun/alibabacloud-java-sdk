// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddClientUserDefineRuleRequest extends TeaModel {
    /**
     * <p>The action type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Add to whitelist</li>
     * <li><strong>1</strong>: Add to blacklist</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ActionType")
    public Integer actionType;

    /**
     * <p>The command line.</p>
     * 
     * <strong>example:</strong>
     * <p>/usr/sbin/s****</p>
     */
    @NameInMap("Cmdline")
    public String cmdline;

    /**
     * <p>The traffic direction for standard IP rules (Type 9). A value of in indicates inbound traffic, and a value of out indicates outbound traffic.</p>
     * 
     * <strong>example:</strong>
     * <p>out</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The file path.</p>
     * 
     * <strong>example:</strong>
     * <p>/etc/pam****</p>
     */
    @NameInMap("FilePath")
    public String filePath;

    /**
     * <p>The IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>10.240.XX.XX</p>
     */
    @NameInMap("IP")
    public String IP;

    /**
     * <p>The list of process hashes.</p>
     * 
     * <strong>example:</strong>
     * <p>0c9045b5bec90f9825f1f3f64dd4****</p>
     */
    @NameInMap("Md5List")
    public String md5List;

    /**
     * <p>The name of the custom rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Rule 1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The new file path for file renaming.</p>
     * 
     * <strong>example:</strong>
     * <p>/etc/pam****</p>
     */
    @NameInMap("NewFilePath")
    public String newFilePath;

    /**
     * <p>The parent command line.</p>
     * 
     * <strong>example:</strong>
     * <p>/usr/sbin/s****</p>
     */
    @NameInMap("ParentCmdline")
    public String parentCmdline;

    /**
     * <p>The parent process path.</p>
     * 
     * <strong>example:</strong>
     * <p>c:/windows/system32/i****</p>
     */
    @NameInMap("ParentProcPath")
    public String parentProcPath;

    /**
     * <p>The operating system to which the rule applies. Specify the platform based on the rule type (Type). Valid values:</p>
     * <ul>
     * <li><strong>linux</strong>: Linux operating system. Supported rule types are 2, 3, 4, 6, 7, 8, and 9.</li>
     * <li><strong>windows</strong>: Windows operating system. Supported rule types are 2, 3, 4, 5, 6, 7, 8, and 9.</li>
     * <li><strong>all</strong>: All operating systems. Supported rule types are 1 and 10.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>linux</p>
     */
    @NameInMap("Platform")
    public String platform;

    /**
     * <p><strong>[Deprecated]</strong> The port number.</p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("Port")
    @Deprecated
    public Integer port;

    /**
     * <p>The port number. Valid values: <strong>1</strong> to <strong>65535</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("PortStr")
    public String portStr;

    /**
     * <p>The process path.</p>
     * 
     * <strong>example:</strong>
     * <p>c:/windows/system32/i****</p>
     */
    @NameInMap("ProcPath")
    public String procPath;

    /**
     * <p>The registry value.</p>
     * 
     * <strong>example:</strong>
     * <p><em>SECOH-QAD.exe</em></p>
     */
    @NameInMap("RegistryContent")
    public String registryContent;

    /**
     * <p>The registry key.</p>
     * 
     * <strong>example:</strong>
     * <p>HKEY_DYN_****</p>
     */
    @NameInMap("RegistryKey")
    public String registryKey;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>Specifies whether machines are automatically added to the rule. Default value: add. Valid values:</p>
     * <ul>
     * <li><strong>add</strong>: Added by default.</li>
     * <li><strong>del</strong>: Not added by default.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>add</p>
     */
    @NameInMap("TargetDefault")
    public String targetDefault;

    /**
     * <p>The rule type. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Process hash.</li>
     * <li><strong>2</strong>: Command line.</li>
     * <li><strong>3</strong>: Process network.</li>
     * <li><strong>4</strong>: File read and write.</li>
     * <li><strong>5</strong>: Registry operation.</li>
     * <li><strong>6</strong>: Dynamic-link library loading.</li>
     * <li><strong>7</strong>: File renaming.</li>
     * <li><strong>8</strong>: Network domain name.</li>
     * <li><strong>9</strong>: Network IP address.</li>
     * <li><strong>10</strong>: File path.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static AddClientUserDefineRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        AddClientUserDefineRuleRequest self = new AddClientUserDefineRuleRequest();
        return TeaModel.build(map, self);
    }

    public AddClientUserDefineRuleRequest setActionType(Integer actionType) {
        this.actionType = actionType;
        return this;
    }
    public Integer getActionType() {
        return this.actionType;
    }

    public AddClientUserDefineRuleRequest setCmdline(String cmdline) {
        this.cmdline = cmdline;
        return this;
    }
    public String getCmdline() {
        return this.cmdline;
    }

    public AddClientUserDefineRuleRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public AddClientUserDefineRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public AddClientUserDefineRuleRequest setFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }
    public String getFilePath() {
        return this.filePath;
    }

    public AddClientUserDefineRuleRequest setIP(String IP) {
        this.IP = IP;
        return this;
    }
    public String getIP() {
        return this.IP;
    }

    public AddClientUserDefineRuleRequest setMd5List(String md5List) {
        this.md5List = md5List;
        return this;
    }
    public String getMd5List() {
        return this.md5List;
    }

    public AddClientUserDefineRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AddClientUserDefineRuleRequest setNewFilePath(String newFilePath) {
        this.newFilePath = newFilePath;
        return this;
    }
    public String getNewFilePath() {
        return this.newFilePath;
    }

    public AddClientUserDefineRuleRequest setParentCmdline(String parentCmdline) {
        this.parentCmdline = parentCmdline;
        return this;
    }
    public String getParentCmdline() {
        return this.parentCmdline;
    }

    public AddClientUserDefineRuleRequest setParentProcPath(String parentProcPath) {
        this.parentProcPath = parentProcPath;
        return this;
    }
    public String getParentProcPath() {
        return this.parentProcPath;
    }

    public AddClientUserDefineRuleRequest setPlatform(String platform) {
        this.platform = platform;
        return this;
    }
    public String getPlatform() {
        return this.platform;
    }

    @Deprecated
    public AddClientUserDefineRuleRequest setPort(Integer port) {
        this.port = port;
        return this;
    }
    public Integer getPort() {
        return this.port;
    }

    public AddClientUserDefineRuleRequest setPortStr(String portStr) {
        this.portStr = portStr;
        return this;
    }
    public String getPortStr() {
        return this.portStr;
    }

    public AddClientUserDefineRuleRequest setProcPath(String procPath) {
        this.procPath = procPath;
        return this;
    }
    public String getProcPath() {
        return this.procPath;
    }

    public AddClientUserDefineRuleRequest setRegistryContent(String registryContent) {
        this.registryContent = registryContent;
        return this;
    }
    public String getRegistryContent() {
        return this.registryContent;
    }

    public AddClientUserDefineRuleRequest setRegistryKey(String registryKey) {
        this.registryKey = registryKey;
        return this;
    }
    public String getRegistryKey() {
        return this.registryKey;
    }

    public AddClientUserDefineRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public AddClientUserDefineRuleRequest setTargetDefault(String targetDefault) {
        this.targetDefault = targetDefault;
        return this;
    }
    public String getTargetDefault() {
        return this.targetDefault;
    }

    public AddClientUserDefineRuleRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
