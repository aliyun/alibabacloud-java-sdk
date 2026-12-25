// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyClientUserDefineRuleRequest extends TeaModel {
    /**
     * <p>The operation type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Adds to the whitelist.</li>
     * <li><strong>1</strong>: Adds to the blacklist.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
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
     * <p>The traffic direction for common IP rules (Type 9). A value of in indicates inbound traffic, and a value of out indicates outbound traffic.</p>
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
     * <p>/etc/pam.d/su****</p>
     */
    @NameInMap("FilePath")
    public String filePath;

    /**
     * <p>The IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>1.1.XX.XX</p>
     */
    @NameInMap("IP")
    public String IP;

    /**
     * <p>The ID of the custom rule.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListClientUserDefineRules~~">ListClientUserDefineRules</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>210****</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The list of process hashes.</p>
     * 
     * <strong>example:</strong>
     * <p>aa5ee3ed4363c9d195a591a70281****,3e522d6f3bf5cf88bb77e9ff3d13****</p>
     */
    @NameInMap("Md5List")
    public String md5List;

    /**
     * <p>The rule name.</p>
     * <blockquote>
     * <p>Note: If the name length exceeds the limit, the operation returns UserDefineRuleNameTooLong (HTTP 400) and the error message The user-defined rule name is too long.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Rule****</p>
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
     * <p>C:/Windows/System32/cmd****</p>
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
     * <p>The port number. <strong>[Deprecated]</strong></p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("Port")
    @Deprecated
    public Integer port;

    /**
     * <p>The port number. Valid values: 1 to 65535.</p>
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
     * <p>/root/1111/****</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("ProcPath")
    public String procPath;

    /**
     * <p>The registry value.</p>
     * 
     * <strong>example:</strong>
     * <p>SECOH-QAD****</p>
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
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
     * <p>The rule type. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: process hash</li>
     * <li><strong>2</strong>: command line</li>
     * <li><strong>3</strong>: process network</li>
     * <li><strong>4</strong>: file read and write</li>
     * <li><strong>5</strong>: registry operation</li>
     * <li><strong>6</strong>: dynamic-link library loading</li>
     * <li><strong>7</strong>: file renaming</li>
     * </ul>
     * <p>This parameter is required. If this parameter is not provided, the service returns InvalidUserDefineRuleType (HTTP 400) and the error message Invalid Type value.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Type")
    public Integer type;

    public static ModifyClientUserDefineRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyClientUserDefineRuleRequest self = new ModifyClientUserDefineRuleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyClientUserDefineRuleRequest setActionType(Integer actionType) {
        this.actionType = actionType;
        return this;
    }
    public Integer getActionType() {
        return this.actionType;
    }

    public ModifyClientUserDefineRuleRequest setCmdline(String cmdline) {
        this.cmdline = cmdline;
        return this;
    }
    public String getCmdline() {
        return this.cmdline;
    }

    public ModifyClientUserDefineRuleRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ModifyClientUserDefineRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyClientUserDefineRuleRequest setFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }
    public String getFilePath() {
        return this.filePath;
    }

    public ModifyClientUserDefineRuleRequest setIP(String IP) {
        this.IP = IP;
        return this;
    }
    public String getIP() {
        return this.IP;
    }

    public ModifyClientUserDefineRuleRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public ModifyClientUserDefineRuleRequest setMd5List(String md5List) {
        this.md5List = md5List;
        return this;
    }
    public String getMd5List() {
        return this.md5List;
    }

    public ModifyClientUserDefineRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyClientUserDefineRuleRequest setNewFilePath(String newFilePath) {
        this.newFilePath = newFilePath;
        return this;
    }
    public String getNewFilePath() {
        return this.newFilePath;
    }

    public ModifyClientUserDefineRuleRequest setParentCmdline(String parentCmdline) {
        this.parentCmdline = parentCmdline;
        return this;
    }
    public String getParentCmdline() {
        return this.parentCmdline;
    }

    public ModifyClientUserDefineRuleRequest setParentProcPath(String parentProcPath) {
        this.parentProcPath = parentProcPath;
        return this;
    }
    public String getParentProcPath() {
        return this.parentProcPath;
    }

    public ModifyClientUserDefineRuleRequest setPlatform(String platform) {
        this.platform = platform;
        return this;
    }
    public String getPlatform() {
        return this.platform;
    }

    @Deprecated
    public ModifyClientUserDefineRuleRequest setPort(Integer port) {
        this.port = port;
        return this;
    }
    public Integer getPort() {
        return this.port;
    }

    public ModifyClientUserDefineRuleRequest setPortStr(String portStr) {
        this.portStr = portStr;
        return this;
    }
    public String getPortStr() {
        return this.portStr;
    }

    public ModifyClientUserDefineRuleRequest setProcPath(String procPath) {
        this.procPath = procPath;
        return this;
    }
    public String getProcPath() {
        return this.procPath;
    }

    public ModifyClientUserDefineRuleRequest setRegistryContent(String registryContent) {
        this.registryContent = registryContent;
        return this;
    }
    public String getRegistryContent() {
        return this.registryContent;
    }

    public ModifyClientUserDefineRuleRequest setRegistryKey(String registryKey) {
        this.registryKey = registryKey;
        return this;
    }
    public String getRegistryKey() {
        return this.registryKey;
    }

    public ModifyClientUserDefineRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyClientUserDefineRuleRequest setType(Integer type) {
        this.type = type;
        return this;
    }
    public Integer getType() {
        return this.type;
    }

}
