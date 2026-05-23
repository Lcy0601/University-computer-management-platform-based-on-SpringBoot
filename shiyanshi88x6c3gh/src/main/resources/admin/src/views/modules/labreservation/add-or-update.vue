
































<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="220px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="No." prop="num" >
					<el-input v-model="ruleForm.num" placeholder="No." clearable  :readonly="ro.num"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="No." prop="num" >
					<el-input v-model="ruleForm.num" placeholder="No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'" label="Reservation No." prop="reservationnumber" >
					<el-input v-model="ruleForm.reservationnumber" placeholder="Reservation No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.reservationnumber" label="Reservation No." prop="reservationnumber" >
					<el-input v-model="ruleForm.reservationnumber" placeholder="Reservation No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Laboratory name" prop="laboratoryname" >
					<el-input v-model="ruleForm.laboratoryname" placeholder="Laboratory name" clearable  :readonly="ro.laboratoryname"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Laboratory name" prop="laboratoryname" >
					<el-input v-model="ruleForm.laboratoryname" placeholder="Laboratory name" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Laboratory type" prop="laboratorytype" >
					<el-input v-model="ruleForm.laboratorytype" placeholder="Laboratory type" clearable  :readonly="ro.laboratorytype"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Laboratory type" prop="laboratorytype" >
					<el-input v-model="ruleForm.laboratorytype" placeholder="Laboratory type" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.picture" label="Image" prop="picture" >
					<file-upload
						tip="Click to upload image"
						action="file/upload"
						:limit="3"
						accept="image/*"
						:disabled="ro.picture"
						:multiple="true"
						:fileUrls="ruleForm.picture?ruleForm.picture:''"
						@change="pictureUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.picture" label="Image" prop="picture" >
					<img v-if="ruleForm.picture.substring(0,4)=='http'&&ruleForm.picture.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.picture" width="100" height="100" @click="imgPreView(ruleForm.tupian)">
					<img v-else-if="ruleForm.picture.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.picture.split(',')[0]" width="100" height="100" @click="imgPreView(ruleForm.tupian.split(',')[0])">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.picture.split(',')" :src="$base.url+item" width="100" height="100" @click="imgPreView($base.url+item)">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Laboratory location" prop="laboratorylocation" >
					<el-input v-model="ruleForm.laboratorylocation" placeholder="Laboratory location" clearable  :readonly="ro.laboratorylocation"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Laboratory location" prop="laboratorylocation" >
					<el-input v-model="ruleForm.laboratorylocation" placeholder="Laboratory location" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Student ID" prop="studentid" >
					<el-input v-model="ruleForm.studentid" placeholder="Student ID" clearable  :readonly="ro.studentid"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Student ID" prop="studentid" >
					<el-input v-model="ruleForm.studentid" placeholder="Student ID" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Department" prop="department" >
					<el-input v-model="ruleForm.department" placeholder="Department" clearable  :readonly="ro.department"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Department" prop="department" >
					<el-input v-model="ruleForm.department" placeholder="Department" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Student name" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="Student name" clearable  :readonly="ro.studentname"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Student name" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="Student name" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Mobile number" prop="mobilephonenumber" >
					<el-input v-model="ruleForm.mobilephonenumber" placeholder="Mobile number" clearable  :readonly="ro.mobilephonenumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Mobile number" prop="mobilephonenumber" >
					<el-input v-model="ruleForm.mobilephonenumber" placeholder="Mobile number" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="Appointment time" prop="appointmentdate" >
					<el-date-picker
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						v-model="ruleForm.appointmentdate" 
						type="date"
						:readonly="ro.appointmentdate"
						placeholder="Appointment time"
					></el-date-picker> 
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.appointmentdate" label="Appointment time" prop="appointmentdate" >
					<el-input v-model="ruleForm.appointmentdate" placeholder="Appointment time" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="Time slot" prop="timeperiod" >
					<el-select :disabled="ro.timeperiod" v-model="ruleForm.timeperiod" placeholder="Select time slot"  filterable>
						<el-option
							v-for="(item,index) in timeperiodOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="Time slot" prop="timeperiod" >
					<el-input v-model="ruleForm.timeperiod"
						placeholder="Time slot" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="Check-in status" prop="checkinstatus" >
					<el-select :disabled="ro.checkinstatus" v-model="ruleForm.checkinstatus" placeholder="Select Check-in status"  filterable>
						<el-option label="Checked in" value="已签到"></el-option>
						<el-option label="Canceled" value="已Cancel"></el-option>
						<el-option label="Pending check-in" value="待签到"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="Check-in status" prop="checkinstatus" >
					<span class="text">{{ checkInReservationDisplay(ruleForm.checkinstatus) }}</span>
				</el-form-item>
			</template>
			<el-form-item class="textarea" v-if="type!='info'" label="Purpose" prop="purpose" >
				<el-input
					style="min-width: 200px; max-width: 600px;"
					type="textarea"
					:rows="8"
					placeholder="Purpose"
					v-model="ruleForm.purpose" >
				</el-input>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.purpose" label="Purpose" prop="purpose"  class="textBox">
				<span class="text">{{ruleForm.purpose}}</span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-queren15"></span>
					Submit
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-guanbi2"></span>
					Cancel
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-fanhui13"></span>
					Back
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	export default {
		data() {
			return {
				id: '',
				type: '',
			
			
				ro:{
					num : false,
					reservationnumber : false,
					laboratoryname : false,
					laboratorytype : false,
					picture : false,
					laboratorylocation : false,
					studentid : false,
					department : false,
					studentname : false,
					mobilephonenumber : false,
					purpose : false,
					appointmentdate : false,
					timeperiod : false,
					checkinstatus : false,
					sfsh : false,
					shhf : false,
				},
			
				ruleForm: {
					num: '',
					reservationnumber: this.getUUID(),
					laboratoryname: '',
					laboratorytype: '',
					picture: '',
					laboratorylocation: '',
					studentid: '',
					department: '',
					studentname: '',
					mobilephonenumber: '',
					purpose: '',
					appointmentdate: '',
					timeperiod: '',
					checkinstatus: '已签到,未签到',
					sfsh: '待审核',
					shhf: '',
				},
				timeperiodOptions: [],

				rules: {
					num: [
					],
					reservationnumber: [
					],
					laboratoryname: [
						{ required: true, message: 'Laboratory name is required', trigger: 'blur' },
					],
					laboratorytype: [
						{ required: true, message: 'Laboratory type is required', trigger: 'blur' },
					],
					picture: [
					],
					laboratorylocation: [
					],
					studentid: [
					],
					department: [
					],
					studentname: [
					],
					mobilephonenumber: [
					],
					purpose: [
					],
					appointmentdate: [
					],
					timeperiod: [
					],
					checkinstatus: [
					],
					sfsh: [
					],
					shhf: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {
			sessionForm() {
				return JSON.parse(this.$storage.getObj('userForm'))
			},
			sessionTable() {
				return this.$storage.get('sessionTable')
			},



		},
		components: {
		},
		created() {
		},
		methods: {
			checkInReservationDisplay(val) {
				if (!val) return '';
				const map = { '已签到': 'Checked in', '已Cancel': 'Canceled', '待签到': 'Pending check-in', '未签到': 'Not checked in' };
				return String(val).split(',').map(s => map[s.trim()] || s.trim()).join(', ');
			},
			imgPreView(url){
				this.$parent.imgPreView(url)
			},
			// Download
			download(file){
				window.open(`${file}`)
			},
			// Initialize
			init(id,type ) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
					for (var o in obj){
						if(o=='num'){
							this.ruleForm.num = obj[o];
							this.ro.num = true;
							continue;
						}
						if(o=='reservationnumber'){
							this.ruleForm.reservationnumber = obj[o];
							this.ro.reservationnumber = true;
							continue;
						}
						if(o=='laboratoryname'){
							this.ruleForm.laboratoryname = obj[o];
							this.ro.laboratoryname = true;
							continue;
						}
						if(o=='laboratorytype'){
							this.ruleForm.laboratorytype = obj[o];
							this.ro.laboratorytype = true;
							continue;
						}
						if(o=='picture'){
							this.ruleForm.picture = obj[o];
							this.ro.picture = true;
							continue;
						}
						if(o=='laboratorylocation'){
							this.ruleForm.laboratorylocation = obj[o];
							this.ro.laboratorylocation = true;
							continue;
						}
						if(o=='studentid'){
							this.ruleForm.studentid = obj[o];
							this.ro.studentid = true;
							continue;
						}
						if(o=='department'){
							this.ruleForm.department = obj[o];
							this.ro.department = true;
							continue;
						}
						if(o=='studentname'){
							this.ruleForm.studentname = obj[o];
							this.ro.studentname = true;
							continue;
						}
						if(o=='mobilephonenumber'){
							this.ruleForm.mobilephonenumber = obj[o];
							this.ro.mobilephonenumber = true;
							continue;
						}
						if(o=='purpose'){
							this.ruleForm.purpose = obj[o];
							this.ro.purpose = true;
							continue;
						}
						if(o=='appointmentdate'){
							this.ruleForm.appointmentdate = obj[o];
							this.ro.appointmentdate = true;
							continue;
						}
						if(o=='timeperiod'){
							this.ruleForm.timeperiod = obj[o];
							this.ro.timeperiod = true;
							continue;
						}
						if(o=='checkinstatus'){
							this.ruleForm.checkinstatus = obj[o];
							this.ro.checkinstatus = true;
							continue;
						}
					}
					this.ruleForm.checkinstatus = '已签到,未签到'; 				}

				// Load user context
				this.$http({
					url: `${this.sessionTable}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(((json.studentid!=''&&json.studentid) || json.studentid==0) && this.sessionTable!="users"){
							this.ruleForm.studentid = json.studentid
							this.ro.studentid = true;
						}
						if(((json.department!=''&&json.department) || json.department==0) && this.sessionTable!="users"){
							this.ruleForm.department = json.department
							this.ro.department = true;
						}
						if(((json.studentname!=''&&json.studentname) || json.studentname==0) && this.sessionTable!="users"){
							this.ruleForm.studentname = json.studentname
							this.ro.studentname = true;
						}
						if(((json.mobilephonenumber!=''&&json.mobilephonenumber) || json.mobilephonenumber==0) && this.sessionTable!="users"){
							this.ruleForm.mobilephonenumber = json.mobilephonenumber
							this.ro.mobilephonenumber = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.timeperiodOptions = "8:00-10:00,10:01-12:00,12:01-14:00,14:01-16:00,16:01-18:00,18:01-20:00,20:01-22:00".split(',')
			
			},
			// Cascading select params

			async info(id) {
				await this.$http({
					url: `labreservation/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						// Normalize upload image URLs for backend
						var reg = new RegExp('http://localhost:8080/shiyanshi88x6c3gh/upload','g')// global replace flag
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// Submit
			async onSubmit() {
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.ruleForm.reservationnumber) {
								this.ruleForm.reservationnumber = String(this.ruleForm.reservationnumber)
							}
							if(this.ruleForm.picture!=null) {
								this.ruleForm.picture = this.ruleForm.picture.replace(new RegExp(this.$base.url,"g"),"");
							}
							var objcross = this.$storage.getObj('crossObj');
							if(!this.ruleForm.id) {
								delete this.ruleForm.userid
							}
							let type = 0
							await this.$http.get('labreservation/list', {
								params: {
									// Title filter
									laboratoryname: this.ruleForm.laboratoryname,
									appointmentdatestart: this.ruleForm.appointmentdate,
									appointmentdateend: this.ruleForm.appointmentdate,
									timeperiod: this.ruleForm.timeperiod,
									sfsh: '是',
								}
							}).then(rs=>{
								if(rs.data.data.list.length) {
									var obj = JSON.parse(localStorage.getItem('crossObj'));
									if(obj.reduciblenum) {
										if(rs.data.data.list.length>=obj.reduciblenum) {
											type = 2
										}
									}else {
										type = 1
									}
								}
							})
							if(type==1) {
								this.$message.error(`This time slot is already booked`)
								return false
							}else if(type==2) {
								this.$message.error(`The reservation limit for this time slot has been reached`)
								return false
							}
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
							}
							await this.$http({
								url: `labreservation/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "Operation succeeded",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.labreservationCrossAddOrUpdateFlag = false;
											this.parent.search();
										}
									});
								} else {
									this.$message.error(data.msg);
								}
							});
						}
					});
			},
			// UUID helper
			getUUID () {
				return new Date().getTime();
			},
			// Back
			back() {
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.labreservationCrossAddOrUpdateFlag = false;
			},
			pictureUploadChange(fileUrls) {
				this.ruleForm.picture = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 10px;
	}
	.add-update-preview {
		border: 0px solid #e5e7eb;
		border-radius: 10px;
		padding: 50px 20% 30px 10%;
		box-shadow: none;
		background: #fff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		margin: 0 0 20px 0;
		width: 49%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 220px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/ .el-form-item.editorBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		font-weight: 500;
		width: 220px;
		font-size: 14px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.editorBox /deep/ .el-form-item__content {
		margin: 0;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor {
		box-shadow: none;
		max-width: 100% !important;
		width: 100%;
		height: auto;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-toolbar {
		border: 1px solid #eee;
		border-radius: 4px 4px 0 0;
		background: none;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container {
		border: 1px solid #eee;
		border-radius: 0 0 4px 4px;
		background: none;
		min-height: 200px;
		border-width: 0px 1px 1px;
	}
	.add-update-preview /deep/.el-form-item.editorBox .editor .ql-container .ql-blank::before {
		color: #999;
	}
	
	.add-update-preview /deep/ .el-form-item.textBox {
		margin: 0 0 20px 0;
		width: 100%;
	}
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 220px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.textBox /deep/ .el-form-item__content {
		margin: 0;
		display: flex;
		align-items: center;
	}
	.add-update-preview /deep/.el-form-item.textBox span.text {
		padding: 0;
		color: #666;
		font-weight: 500;
		display: inline-block;
		font-size: 16px;
		line-height: 40px;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border: 0px solid #ddd;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 12px;
		box-shadow: none;
		outline: none;
		color: #999;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 10px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f5f5f5;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 0 10px 0 30px;
		box-shadow: none;
		outline: none;
		color: #333;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 10px 0 30px;
		box-shadow: none;
		outline: none;
		color: #999;
		background: #f5f5f5;
		width: 100%;
		font-size: 16px;
		height: 40px;
	}
	.add-update-preview .viewBtn {
		border: 0;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #fff;
		background: #1678ff50;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 0;
		cursor: pointer;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #fff;
		background: #1678ff50;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 0 15px;
		margin: 0 20px 0 0;
		outline: none;
		color: #000;
		background: #eee;
		width: auto;
		font-size: 14px;
		line-height: 40px;
		height: 40px;
		.iconfont {
			margin: 0 2px;
			color: #000;
			font-size: 14px;
			height: 40px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border: 1px solid #eee;
		cursor: pointer;
		border-radius: 6px;
		color: #999;
		width: 80px;
		font-size: 26px;
		line-height: 80px;
		text-align: center;
		height: 80px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #838fa1;
	}
	.add-update-preview /deep/ .el-form-item.fileupload {
		margin: 0 0 20px 0;
		width: 48%;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 220px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.fileupload /deep/ .el-form-item__content {
		margin: 0 0 0 80px;
		display: flex;
		align-items: center;
	}
	.add-update-preview .el-form-item.fileupload /deep/ .el-upload-dragger {
		border: 1px solid #eee;
		cursor: pointer;
		background-color: #fff;
		border-radius: 6px;
		padding: 0px 20px 20px;
		overflow: hidden;
		width: auto;
		box-sizing: border-box;
		text-align: center;
		height: auto;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-icon-upload {
		margin: 0;
		color: #1678ff50;
		font-size: 60px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text {
		color: #606266;
		textalign: center;
		fontsize: 14px;
		line-height: 1;
	}
	.add-update-preview .el-form-item.fileupload .el-upload-dragger /deep/ .el-upload__text em {
		fontstyle: normal;
		color: #000;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #eee;
		border-radius: 4px;
		padding: 12px;
		box-shadow: none;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
		border: 0;
		cursor: not-allowed;
		border-radius: 4px;
		padding: 12px;
		box-shadow: none;
		outline: none;
		color: #666;
		width: 100%;
		font-size: 16px;
		height: auto;
	}
	.add-update-preview /deep/ .el-form-item.btn {
		padding: 0;
		margin: 10px auto 0;
		display: flex;
		width: 100%;
		justify-content: center;
		.btn1 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff80;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff80;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #fff;
			background: #1678ff;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 1px solid #eee;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #000;
			background: #f5f5f5;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 1px solid #eee;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 4px;
			outline: none;
			color: #000;
			background: #f5f5f5;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #333;
				display: none;
				font-size: 16px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__label {
		padding: 0 10px 0 0;
		color: #666;
		white-space: nowrap;
		font-weight: 500;
		width: 220px;
		font-size: 16px;
		line-height: 40px;
		text-align: right;
	}
	
	.add-update-preview .el-form-item.btn /deep/ .el-form-item__content {
	}
</style>
