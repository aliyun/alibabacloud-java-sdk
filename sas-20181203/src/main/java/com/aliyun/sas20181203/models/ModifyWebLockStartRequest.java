// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyWebLockStartRequest extends TeaModel {
    /**
     * <p>The protection mode. Valid values:</p>
     * <ul>
     * <li><strong>block</strong>: block</li>
     * <li><strong>audit</strong>: alerting</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>block</p>
     */
    @NameInMap("DefenceMode")
    public String defenceMode;

    /**
     * <p>Specifies the protected directory. Separate multiple directories with commas (,).</p>
     * <p>When the server stores the directory, a slash (/) is automatically appended to the end of the directory path. Use a path format with a trailing slash to avoid matching inconsistencies.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/home/admin/tomcat</p>
     */
    @NameInMap("Dir")
    public String dir;

    /**
     * <p>Specifies the directory addresses for which web tamper-proofing protection is not required, which are excluded directories.</p>
     * <blockquote>
     * <p>If the protection mode <strong>Mode</strong> is set to <strong>blacklist</strong>, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/home/admin/java</p>
     */
    @NameInMap("ExclusiveDir")
    public String exclusiveDir;

    /**
     * <p>Specifies the files for which web tamper-proofing protection is not required, which are excluded files.</p>
     * <blockquote>
     * <p>If the protection mode <strong>Mode</strong> is set to <strong>blacklist</strong>, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/home/admin/tomcat/localhost.log</p>
     */
    @NameInMap("ExclusiveFile")
    public String exclusiveFile;

    /**
     * <p>Specifies the file types for which web tamper-proofing protection is not required, which are excluded file types. Separate multiple file types with semicolons. Valid values:</p>
     * <ul>
     * <li>php</li>
     * <li>jsp</li>
     * <li>asp</li>
     * <li>aspx</li>
     * <li>js</li>
     * <li>cgi</li>
     * <li>html</li>
     * <li>htm</li>
     * <li>xml</li>
     * <li>shtml</li>
     * <li>shtm</li>
     * <li>jpg</li>
     * <li>gif</li>
     * <li>png</li>
     * </ul>
     * <blockquote>
     * <p>If the protection mode <strong>Mode</strong> is set to <strong>blacklist</strong>, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>jpg</p>
     */
    @NameInMap("ExclusiveFileType")
    public String exclusiveFileType;

    /**
     * <p>Specifies the file types that require web tamper-proofing protection. Separate multiple file types with semicolons. Valid values:</p>
     * <ul>
     * <li>php</li>
     * <li>jsp</li>
     * <li>asp</li>
     * <li>aspx</li>
     * <li>js</li>
     * <li>cgi</li>
     * <li>html</li>
     * <li>htm</li>
     * <li>xml</li>
     * <li>shtml</li>
     * <li>shtm</li>
     * <li>jpg</li>
     * <li>gif</li>
     * <li>png</li>
     * </ul>
     * <blockquote>
     * <p>If the protection mode <strong>Mode</strong> is set to <strong>whitelist</strong>, you must configure this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>php</p>
     */
    @NameInMap("InclusiveFileType")
    public String inclusiveFileType;

    /**
     * <p>Configures the local backup path to securely back up the protected directory.<br>The format of the protected directory address may differ between Linux and Windows servers. Make sure that you enter the correct format. You can refer to the following directory formats:</p>
     * <ul>
     * <li>Linux server: /usr/local/aegis/bak</li>
     * <li>Windows server: C:\Program Files (x86)\Alibaba\Aegis\bak</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/usr/local/backup</p>
     */
    @NameInMap("LocalBackupDir")
    public String localBackupDir;

    /**
     * <p>Specifies the protection type. Valid values:</p>
     * <ul>
     * <li><strong>whitelist</strong>: whitelist mode. Protects the added protected directories and file types.</li>
     * <li><strong>blacklist</strong>: blacklist mode. Protects all non-excluded subdirectories, file types, and specified files under the added protected directory.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>whitelist</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>Specifies the UUID of the server to be protected.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>80d2f7d6-31a9-4d7f-8ff4-7ecc42f89ca****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static ModifyWebLockStartRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyWebLockStartRequest self = new ModifyWebLockStartRequest();
        return TeaModel.build(map, self);
    }

    public ModifyWebLockStartRequest setDefenceMode(String defenceMode) {
        this.defenceMode = defenceMode;
        return this;
    }
    public String getDefenceMode() {
        return this.defenceMode;
    }

    public ModifyWebLockStartRequest setDir(String dir) {
        this.dir = dir;
        return this;
    }
    public String getDir() {
        return this.dir;
    }

    public ModifyWebLockStartRequest setExclusiveDir(String exclusiveDir) {
        this.exclusiveDir = exclusiveDir;
        return this;
    }
    public String getExclusiveDir() {
        return this.exclusiveDir;
    }

    public ModifyWebLockStartRequest setExclusiveFile(String exclusiveFile) {
        this.exclusiveFile = exclusiveFile;
        return this;
    }
    public String getExclusiveFile() {
        return this.exclusiveFile;
    }

    public ModifyWebLockStartRequest setExclusiveFileType(String exclusiveFileType) {
        this.exclusiveFileType = exclusiveFileType;
        return this;
    }
    public String getExclusiveFileType() {
        return this.exclusiveFileType;
    }

    public ModifyWebLockStartRequest setInclusiveFileType(String inclusiveFileType) {
        this.inclusiveFileType = inclusiveFileType;
        return this;
    }
    public String getInclusiveFileType() {
        return this.inclusiveFileType;
    }

    public ModifyWebLockStartRequest setLocalBackupDir(String localBackupDir) {
        this.localBackupDir = localBackupDir;
        return this;
    }
    public String getLocalBackupDir() {
        return this.localBackupDir;
    }

    public ModifyWebLockStartRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public ModifyWebLockStartRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
