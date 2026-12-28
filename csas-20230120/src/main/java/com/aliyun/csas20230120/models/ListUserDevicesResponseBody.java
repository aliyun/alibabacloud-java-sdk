// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class ListUserDevicesResponseBody extends TeaModel {
    /**
     * <p>The list of endpoint devices.</p>
     */
    @NameInMap("Devices")
    public java.util.List<ListUserDevicesResponseBodyDevices> devices;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>5FEF5CFA-14CC-5DE5-BD1F-AFFE0996E71D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of endpoint devices.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalNum")
    public Long totalNum;

    public static ListUserDevicesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUserDevicesResponseBody self = new ListUserDevicesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUserDevicesResponseBody setDevices(java.util.List<ListUserDevicesResponseBodyDevices> devices) {
        this.devices = devices;
        return this;
    }
    public java.util.List<ListUserDevicesResponseBodyDevices> getDevices() {
        return this.devices;
    }

    public ListUserDevicesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUserDevicesResponseBody setTotalNum(Long totalNum) {
        this.totalNum = totalNum;
        return this;
    }
    public Long getTotalNum() {
        return this.totalNum;
    }

    public static class ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo extends TeaModel {
        /**
         * <p>The version number of the graphics adapter driver.</p>
         * 
         * <strong>example:</strong>
         * <p>32.0.15.6603</p>
         */
        @NameInMap("DriverVersion")
        public String driverVersion;

        /**
         * <p>The GPU memory capacity or memory sharing mode of the graphics adapter. For example, 8 GB indicates a GPU memory capacity of 8 GB, shared indicates shared memory, and unified indicates unified memory.</p>
         * 
         * <strong>example:</strong>
         * <p>8 GB</p>
         */
        @NameInMap("Memory")
        public String memory;

        /**
         * <p>The model of the graphics adapter.</p>
         * 
         * <strong>example:</strong>
         * <p>NVIDIA GeForce RTX 4060 Laptop GPU</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the graphics adapter. Valid values:</p>
         * <ul>
         * <li><strong>integrated</strong>: Integrated graphics.</li>
         * <li><strong>discrete</strong>: Discrete graphics.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>discrete</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo self = new ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo();
            return TeaModel.build(map, self);
        }

        public ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo setDriverVersion(String driverVersion) {
            this.driverVersion = driverVersion;
            return this;
        }
        public String getDriverVersion() {
            return this.driverVersion;
        }

        public ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo setMemory(String memory) {
            this.memory = memory;
            return this;
        }
        public String getMemory() {
            return this.memory;
        }

        public ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListUserDevicesResponseBodyDevicesNetInterfaceInfo extends TeaModel {
        /**
         * <p>The IPv4 address of the NIC.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XX.XX</p>
         */
        @NameInMap("IP")
        public String IP;

        /**
         * <p>The alias of the network interface in Windows.</p>
         * 
         * <strong>example:</strong>
         * <p>Ethernet</p>
         */
        @NameInMap("InterfaceName")
        public String interfaceName;

        /**
         * <p>Indicates whether the NIC is the primary NIC. A value of true indicates yes, and a value of false indicates no. If this field is not returned, it cannot be determined whether the NIC is the primary NIC.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsPrimary")
        public Boolean isPrimary;

        /**
         * <p>The MAC address of the NIC.</p>
         * 
         * <strong>example:</strong>
         * <p>00:16:XX:XX:7c:46</p>
         */
        @NameInMap("Mac")
        public String mac;

        /**
         * <p>The model of the NIC in macOS or Linux.</p>
         * 
         * <strong>example:</strong>
         * <p>Intel Ethernet Controller I225-V</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The name of the NIC. Windows returns the device description of the NIC, while macOS and Linux return the network interface name.</p>
         * 
         * <strong>example:</strong>
         * <p>eth0</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The connection status of the NIC. Valid values:</p>
         * <ul>
         * <li><strong>connected</strong>: connected</li>
         * <li><strong>disconnected</strong>: disconnected</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>connected</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The type of the NIC. Valid values:</p>
         * <ul>
         * <li><strong>wired</strong>: wired NIC</li>
         * <li><strong>wifi</strong>: wireless NIC</li>
         * <li><strong>virtual</strong>: virtual NIC</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>wired</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListUserDevicesResponseBodyDevicesNetInterfaceInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUserDevicesResponseBodyDevicesNetInterfaceInfo self = new ListUserDevicesResponseBodyDevicesNetInterfaceInfo();
            return TeaModel.build(map, self);
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setIP(String IP) {
            this.IP = IP;
            return this;
        }
        public String getIP() {
            return this.IP;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setInterfaceName(String interfaceName) {
            this.interfaceName = interfaceName;
            return this;
        }
        public String getInterfaceName() {
            return this.interfaceName;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setIsPrimary(Boolean isPrimary) {
            this.isPrimary = isPrimary;
            return this;
        }
        public Boolean getIsPrimary() {
            return this.isPrimary;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setMac(String mac) {
            this.mac = mac;
            return this;
        }
        public String getMac() {
            return this.mac;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListUserDevicesResponseBodyDevicesNetInterfaceInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListUserDevicesResponseBodyDevices extends TeaModel {
        /**
         * <p>The client status. Valid values:</p>
         * <ul>
         * <li><strong>Online</strong>: Online.</li>
         * <li><strong>Offline</strong>: Offline.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Online</p>
         */
        @NameInMap("AppStatus")
        public String appStatus;

        /**
         * <p>The client version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.2.0</p>
         */
        @NameInMap("AppVersion")
        public String appVersion;

        /**
         * <p>The automatic logon status of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("AutoLoginStatus")
        public String autoLoginStatus;

        /**
         * <p>The CPU model of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>Apple M1</p>
         */
        @NameInMap("CPU")
        public String CPU;

        /**
         * <p>The city to which the public IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou City</p>
         */
        @NameInMap("City")
        public String city;

        /**
         * <p>The city in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Beijing City</p>
         */
        @NameInMap("CityEn")
        public String cityEn;

        /**
         * <p>The city in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>北京市</p>
         */
        @NameInMap("CityZh")
        public String cityZh;

        /**
         * <p>The continent to which the public IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia</p>
         */
        @NameInMap("Continent")
        public String continent;

        /**
         * <p>The continent in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia</p>
         */
        @NameInMap("ContinentEn")
        public String continentEn;

        /**
         * <p>The continent in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>亚洲</p>
         */
        @NameInMap("ContinentZh")
        public String continentZh;

        /**
         * <p>The country to which the public IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        @NameInMap("Country")
        public String country;

        /**
         * <p>The country in English.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        @NameInMap("CountryEn")
        public String countryEn;

        /**
         * <p>The country in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>中国</p>
         */
        @NameInMap("CountryZh")
        public String countryZh;

        /**
         * <p>The registration time of the endpoint device. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-07-17 18:46:55</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The department to which the user belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Test Department</p>
         */
        @NameInMap("Department")
        public String department;

        /**
         * <p>The ownership of the terminal device. Valid values:</p>
         * <ul>
         * <li><strong>Personal</strong>: Personal device.</li>
         * <li><strong>Company</strong>: Company device.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Company</p>
         */
        @NameInMap("DeviceBelong")
        public String deviceBelong;

        /**
         * <p>The model of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>MacBookPro17,1</p>
         */
        @NameInMap("DeviceModel")
        public String deviceModel;

        /**
         * <p>The status of the endpoint device. Valid values:</p>
         * <ul>
         * <li><strong>Online</strong>: online</li>
         * <li><strong>Offline</strong>: offline</li>
         * <li><strong>LongTermOffline</strong>: long-term offline</li>
         * <li><strong>Locked</strong>: locked</li>
         * <li><strong>Lost</strong>: lost</li>
         * <li><strong>Unbound</strong>: unbound</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Online</p>
         */
        @NameInMap("DeviceStatus")
        public String deviceStatus;

        /**
         * <p>The ID of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>36efa42d-2c32-c4dc-e3fc-8541e33a****</p>
         */
        @NameInMap("DeviceTag")
        public String deviceTag;

        /**
         * <p>The operating system type of the terminal device. Valid values:</p>
         * <ul>
         * <li><strong>Windows</strong>: Windows.</li>
         * <li><strong>macOS</strong>: macOS.</li>
         * <li><strong>Linux</strong>: Linux.</li>
         * <li><strong>Android</strong>: Android.</li>
         * <li><strong>iOS</strong>: iOS.</li>
         * <li><strong>Windows_Wuying</strong>: WUYING Workspace.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Windows</p>
         */
        @NameInMap("DeviceType")
        public String deviceType;

        /**
         * <p>The operating system version of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>3.5.1</p>
         */
        @NameInMap("DeviceVersion")
        public String deviceVersion;

        /**
         * <p>The disk model of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>APPLE SSD AP0512Q Media</p>
         */
        @NameInMap("Disk")
        public String disk;

        /**
         * <p>The disk encryption status of the user terminal device. Valid values: Unsupported (encryption is not supported), Unencrypted (not encrypted), Encrypting (encrypting), Encrypted (encrypted), and EncryptFailed (encryption failed). If the status is not reported, is null, or is unknown, Unencrypted is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Unsupported</p>
         */
        @NameInMap("DiskEncryptStatus")
        public String diskEncryptStatus;

        /**
         * <p>The reason why disk encryption failed or is not supported on the user terminal device. This reason is returned only when DiskEncryptStatus is Unsupported or EncryptFailed. For other statuses, an empty string is returned. Maximum length: 512 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>The current operating system version does not support BitLocker</p>
         */
        @NameInMap("DiskEncryptStatusReason")
        public String diskEncryptStatusReason;

        /**
         * <p>The office data protection status. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
         * <li><strong>Unauthorized</strong>: Unauthorized.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("DlpStatus")
        public String dlpStatus;

        /**
         * <p>The anti-intrusion status. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: enabled</li>
         * <li><strong>Disabled</strong>: disabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("EdrStatus")
        public String edrStatus;

        /**
         * <p>The list of full department paths.</p>
         */
        @NameInMap("FullDepartment")
        public java.util.List<String> fullDepartment;

        /**
         * <p>The list of graphics adapters on the endpoint device. Each element represents a graphics adapter. This field may not be returned if graphics adapter information is not reported.</p>
         */
        @NameInMap("GraphicsAdapterInfo")
        public java.util.List<ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo> graphicsAdapterInfo;

        /**
         * <p>The name of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>win10-64bit</p>
         */
        @NameInMap("Hostname")
        public String hostname;

        /**
         * <p>The Internet access status. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("IaStatus")
        public String iaStatus;

        /**
         * <p>The internal IP address of the terminal device.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XX.XX</p>
         */
        @NameInMap("InnerIP")
        public String innerIP;

        /**
         * <p>Specifies whether the device is joined to an Active Directory (AD) domain.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("JoinAdDomain")
        public Boolean joinAdDomain;

        /**
         * <p>The MAC address of the terminal device.</p>
         * 
         * <strong>example:</strong>
         * <p>00:16:XX:XX:7c:46</p>
         */
        @NameInMap("Mac")
        public String mac;

        /**
         * <p>The IDs of the matched device groups.</p>
         */
        @NameInMap("MatchDeviceGroupIds")
        public java.util.List<String> matchDeviceGroupIds;

        /**
         * <p>The memory capacity of the endpoint device. Unit: GB.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("Memory")
        public String memory;

        /**
         * <p>The network access control status. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("NacStatus")
        public String nacStatus;

        /**
         * <p>The list of NICs on the endpoint device.</p>
         */
        @NameInMap("NetInterfaceInfo")
        public java.util.List<ListUserDevicesResponseBodyDevicesNetInterfaceInfo> netInterfaceInfo;

        /**
         * <p>The internal network access status. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("PaStatus")
        public String paStatus;

        /**
         * <p>The province to which the public IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang</p>
         */
        @NameInMap("Province")
        public String province;

        /**
         * <p>The province in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Beijing</p>
         */
        @NameInMap("ProvinceEn")
        public String provinceEn;

        /**
         * <p>The province in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>北京市</p>
         */
        @NameInMap("ProvinceZh")
        public String provinceZh;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>su_e8f218fb171edd167c2ad917d21f53148bdefc510ca1f3c3cc0249d3643d****</p>
         */
        @NameInMap("SaseUserId")
        public String saseUserId;

        /**
         * <p>Specifies whether sharing is enabled for the device. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Sharing is enabled.</li>
         * <li><strong>false</strong>: Sharing is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SharingStatus")
        public Boolean sharingStatus;

        /**
         * <p>The serial number of the baseboard.</p>
         * 
         * <strong>example:</strong>
         * <p>PJGGU00WBD****</p>
         */
        @NameInMap("SnBaseBoard")
        public String snBaseBoard;

        /**
         * <p>The serial number of the BIOS.</p>
         * 
         * <strong>example:</strong>
         * <p>5CG003****</p>
         */
        @NameInMap("SnBios")
        public String snBios;

        /**
         * <p>The serial number of the hard disk.</p>
         * 
         * <strong>example:</strong>
         * <p>WD-WXR1A99A****</p>
         */
        @NameInMap("SnDiskDrive")
        public String snDiskDrive;

        /**
         * <p>The serial number of the processor.</p>
         * 
         * <strong>example:</strong>
         * <p>BFEBFBFF0008****</p>
         */
        @NameInMap("SnProcessor")
        public String snProcessor;

        /**
         * <p>The system serial number.</p>
         * 
         * <strong>example:</strong>
         * <p>KVN9C9****</p>
         */
        @NameInMap("SnSystem")
        public String snSystem;

        /**
         * <p>The logon IP address of the endpoint device.</p>
         * 
         * <strong>example:</strong>
         * <p>11.49.XX.XX</p>
         */
        @NameInMap("SrcIP")
        public String srcIP;

        /**
         * <p>The expiration time for temporarily disabling network access control, in UNIX timestamp format and measured in seconds. If temporary disablement is not configured, is enabled in advance, or has expired, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TunnelDisabledUntil")
        public Long tunnelDisabledUntil;

        /**
         * <p>The network access control configuration status of the user terminal device. This field only reflects the configuration and cannot be used to determine the actual connection status of the client. Network access control applies only to Windows, macOS, and Linux clients, and does not affect mobile devices. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled. The terminal connects according to the original policy.</li>
         * <li><strong>Disabled</strong>: Temporarily disabled. It will be automatically enabled upon expiration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("TunnelStatus")
        public String tunnelStatus;

        /**
         * <p>The last online time of the endpoint device. Format: YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-08-24 19:04:42</p>
         */
        @NameInMap("UpdateTime")
        public String updateTime;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>Mr. Wang</p>
         */
        @NameInMap("Username")
        public String username;

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>Test workspace</p>
         */
        @NameInMap("Workshop")
        public String workshop;

        public static ListUserDevicesResponseBodyDevices build(java.util.Map<String, ?> map) throws Exception {
            ListUserDevicesResponseBodyDevices self = new ListUserDevicesResponseBodyDevices();
            return TeaModel.build(map, self);
        }

        public ListUserDevicesResponseBodyDevices setAppStatus(String appStatus) {
            this.appStatus = appStatus;
            return this;
        }
        public String getAppStatus() {
            return this.appStatus;
        }

        public ListUserDevicesResponseBodyDevices setAppVersion(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }
        public String getAppVersion() {
            return this.appVersion;
        }

        public ListUserDevicesResponseBodyDevices setAutoLoginStatus(String autoLoginStatus) {
            this.autoLoginStatus = autoLoginStatus;
            return this;
        }
        public String getAutoLoginStatus() {
            return this.autoLoginStatus;
        }

        public ListUserDevicesResponseBodyDevices setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }
        public String getCPU() {
            return this.CPU;
        }

        public ListUserDevicesResponseBodyDevices setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public ListUserDevicesResponseBodyDevices setCityEn(String cityEn) {
            this.cityEn = cityEn;
            return this;
        }
        public String getCityEn() {
            return this.cityEn;
        }

        public ListUserDevicesResponseBodyDevices setCityZh(String cityZh) {
            this.cityZh = cityZh;
            return this;
        }
        public String getCityZh() {
            return this.cityZh;
        }

        public ListUserDevicesResponseBodyDevices setContinent(String continent) {
            this.continent = continent;
            return this;
        }
        public String getContinent() {
            return this.continent;
        }

        public ListUserDevicesResponseBodyDevices setContinentEn(String continentEn) {
            this.continentEn = continentEn;
            return this;
        }
        public String getContinentEn() {
            return this.continentEn;
        }

        public ListUserDevicesResponseBodyDevices setContinentZh(String continentZh) {
            this.continentZh = continentZh;
            return this;
        }
        public String getContinentZh() {
            return this.continentZh;
        }

        public ListUserDevicesResponseBodyDevices setCountry(String country) {
            this.country = country;
            return this;
        }
        public String getCountry() {
            return this.country;
        }

        public ListUserDevicesResponseBodyDevices setCountryEn(String countryEn) {
            this.countryEn = countryEn;
            return this;
        }
        public String getCountryEn() {
            return this.countryEn;
        }

        public ListUserDevicesResponseBodyDevices setCountryZh(String countryZh) {
            this.countryZh = countryZh;
            return this;
        }
        public String getCountryZh() {
            return this.countryZh;
        }

        public ListUserDevicesResponseBodyDevices setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListUserDevicesResponseBodyDevices setDepartment(String department) {
            this.department = department;
            return this;
        }
        public String getDepartment() {
            return this.department;
        }

        public ListUserDevicesResponseBodyDevices setDeviceBelong(String deviceBelong) {
            this.deviceBelong = deviceBelong;
            return this;
        }
        public String getDeviceBelong() {
            return this.deviceBelong;
        }

        public ListUserDevicesResponseBodyDevices setDeviceModel(String deviceModel) {
            this.deviceModel = deviceModel;
            return this;
        }
        public String getDeviceModel() {
            return this.deviceModel;
        }

        public ListUserDevicesResponseBodyDevices setDeviceStatus(String deviceStatus) {
            this.deviceStatus = deviceStatus;
            return this;
        }
        public String getDeviceStatus() {
            return this.deviceStatus;
        }

        public ListUserDevicesResponseBodyDevices setDeviceTag(String deviceTag) {
            this.deviceTag = deviceTag;
            return this;
        }
        public String getDeviceTag() {
            return this.deviceTag;
        }

        public ListUserDevicesResponseBodyDevices setDeviceType(String deviceType) {
            this.deviceType = deviceType;
            return this;
        }
        public String getDeviceType() {
            return this.deviceType;
        }

        public ListUserDevicesResponseBodyDevices setDeviceVersion(String deviceVersion) {
            this.deviceVersion = deviceVersion;
            return this;
        }
        public String getDeviceVersion() {
            return this.deviceVersion;
        }

        public ListUserDevicesResponseBodyDevices setDisk(String disk) {
            this.disk = disk;
            return this;
        }
        public String getDisk() {
            return this.disk;
        }

        public ListUserDevicesResponseBodyDevices setDiskEncryptStatus(String diskEncryptStatus) {
            this.diskEncryptStatus = diskEncryptStatus;
            return this;
        }
        public String getDiskEncryptStatus() {
            return this.diskEncryptStatus;
        }

        public ListUserDevicesResponseBodyDevices setDiskEncryptStatusReason(String diskEncryptStatusReason) {
            this.diskEncryptStatusReason = diskEncryptStatusReason;
            return this;
        }
        public String getDiskEncryptStatusReason() {
            return this.diskEncryptStatusReason;
        }

        public ListUserDevicesResponseBodyDevices setDlpStatus(String dlpStatus) {
            this.dlpStatus = dlpStatus;
            return this;
        }
        public String getDlpStatus() {
            return this.dlpStatus;
        }

        public ListUserDevicesResponseBodyDevices setEdrStatus(String edrStatus) {
            this.edrStatus = edrStatus;
            return this;
        }
        public String getEdrStatus() {
            return this.edrStatus;
        }

        public ListUserDevicesResponseBodyDevices setFullDepartment(java.util.List<String> fullDepartment) {
            this.fullDepartment = fullDepartment;
            return this;
        }
        public java.util.List<String> getFullDepartment() {
            return this.fullDepartment;
        }

        public ListUserDevicesResponseBodyDevices setGraphicsAdapterInfo(java.util.List<ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo> graphicsAdapterInfo) {
            this.graphicsAdapterInfo = graphicsAdapterInfo;
            return this;
        }
        public java.util.List<ListUserDevicesResponseBodyDevicesGraphicsAdapterInfo> getGraphicsAdapterInfo() {
            return this.graphicsAdapterInfo;
        }

        public ListUserDevicesResponseBodyDevices setHostname(String hostname) {
            this.hostname = hostname;
            return this;
        }
        public String getHostname() {
            return this.hostname;
        }

        public ListUserDevicesResponseBodyDevices setIaStatus(String iaStatus) {
            this.iaStatus = iaStatus;
            return this;
        }
        public String getIaStatus() {
            return this.iaStatus;
        }

        public ListUserDevicesResponseBodyDevices setInnerIP(String innerIP) {
            this.innerIP = innerIP;
            return this;
        }
        public String getInnerIP() {
            return this.innerIP;
        }

        public ListUserDevicesResponseBodyDevices setJoinAdDomain(Boolean joinAdDomain) {
            this.joinAdDomain = joinAdDomain;
            return this;
        }
        public Boolean getJoinAdDomain() {
            return this.joinAdDomain;
        }

        public ListUserDevicesResponseBodyDevices setMac(String mac) {
            this.mac = mac;
            return this;
        }
        public String getMac() {
            return this.mac;
        }

        public ListUserDevicesResponseBodyDevices setMatchDeviceGroupIds(java.util.List<String> matchDeviceGroupIds) {
            this.matchDeviceGroupIds = matchDeviceGroupIds;
            return this;
        }
        public java.util.List<String> getMatchDeviceGroupIds() {
            return this.matchDeviceGroupIds;
        }

        public ListUserDevicesResponseBodyDevices setMemory(String memory) {
            this.memory = memory;
            return this;
        }
        public String getMemory() {
            return this.memory;
        }

        public ListUserDevicesResponseBodyDevices setNacStatus(String nacStatus) {
            this.nacStatus = nacStatus;
            return this;
        }
        public String getNacStatus() {
            return this.nacStatus;
        }

        public ListUserDevicesResponseBodyDevices setNetInterfaceInfo(java.util.List<ListUserDevicesResponseBodyDevicesNetInterfaceInfo> netInterfaceInfo) {
            this.netInterfaceInfo = netInterfaceInfo;
            return this;
        }
        public java.util.List<ListUserDevicesResponseBodyDevicesNetInterfaceInfo> getNetInterfaceInfo() {
            return this.netInterfaceInfo;
        }

        public ListUserDevicesResponseBodyDevices setPaStatus(String paStatus) {
            this.paStatus = paStatus;
            return this;
        }
        public String getPaStatus() {
            return this.paStatus;
        }

        public ListUserDevicesResponseBodyDevices setProvince(String province) {
            this.province = province;
            return this;
        }
        public String getProvince() {
            return this.province;
        }

        public ListUserDevicesResponseBodyDevices setProvinceEn(String provinceEn) {
            this.provinceEn = provinceEn;
            return this;
        }
        public String getProvinceEn() {
            return this.provinceEn;
        }

        public ListUserDevicesResponseBodyDevices setProvinceZh(String provinceZh) {
            this.provinceZh = provinceZh;
            return this;
        }
        public String getProvinceZh() {
            return this.provinceZh;
        }

        public ListUserDevicesResponseBodyDevices setSaseUserId(String saseUserId) {
            this.saseUserId = saseUserId;
            return this;
        }
        public String getSaseUserId() {
            return this.saseUserId;
        }

        public ListUserDevicesResponseBodyDevices setSharingStatus(Boolean sharingStatus) {
            this.sharingStatus = sharingStatus;
            return this;
        }
        public Boolean getSharingStatus() {
            return this.sharingStatus;
        }

        public ListUserDevicesResponseBodyDevices setSnBaseBoard(String snBaseBoard) {
            this.snBaseBoard = snBaseBoard;
            return this;
        }
        public String getSnBaseBoard() {
            return this.snBaseBoard;
        }

        public ListUserDevicesResponseBodyDevices setSnBios(String snBios) {
            this.snBios = snBios;
            return this;
        }
        public String getSnBios() {
            return this.snBios;
        }

        public ListUserDevicesResponseBodyDevices setSnDiskDrive(String snDiskDrive) {
            this.snDiskDrive = snDiskDrive;
            return this;
        }
        public String getSnDiskDrive() {
            return this.snDiskDrive;
        }

        public ListUserDevicesResponseBodyDevices setSnProcessor(String snProcessor) {
            this.snProcessor = snProcessor;
            return this;
        }
        public String getSnProcessor() {
            return this.snProcessor;
        }

        public ListUserDevicesResponseBodyDevices setSnSystem(String snSystem) {
            this.snSystem = snSystem;
            return this;
        }
        public String getSnSystem() {
            return this.snSystem;
        }

        public ListUserDevicesResponseBodyDevices setSrcIP(String srcIP) {
            this.srcIP = srcIP;
            return this;
        }
        public String getSrcIP() {
            return this.srcIP;
        }

        public ListUserDevicesResponseBodyDevices setTunnelDisabledUntil(Long tunnelDisabledUntil) {
            this.tunnelDisabledUntil = tunnelDisabledUntil;
            return this;
        }
        public Long getTunnelDisabledUntil() {
            return this.tunnelDisabledUntil;
        }

        public ListUserDevicesResponseBodyDevices setTunnelStatus(String tunnelStatus) {
            this.tunnelStatus = tunnelStatus;
            return this;
        }
        public String getTunnelStatus() {
            return this.tunnelStatus;
        }

        public ListUserDevicesResponseBodyDevices setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListUserDevicesResponseBodyDevices setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

        public ListUserDevicesResponseBodyDevices setWorkshop(String workshop) {
            this.workshop = workshop;
            return this;
        }
        public String getWorkshop() {
            return this.workshop;
        }

    }

}
