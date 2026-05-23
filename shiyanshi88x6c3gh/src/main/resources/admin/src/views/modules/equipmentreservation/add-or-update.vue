
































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
				<el-form-item class="input" v-if="type!='info'" label="Reservation No." prop="reservationnumber" >
					<el-input v-model="ruleForm.reservationnumber" placeholder="Reservation No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.reservationnumber" label="Reservation No." prop="reservationnumber" >
					<el-input v-model="ruleForm.reservationnumber" placeholder="Reservation No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Equipment No." prop="equipmentnumber" >
					<el-input v-model="ruleForm.equipmentnumber" placeholder="Equipment No." clearable  :readonly="ro.equipmentnumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Equipment No." prop="equipmentnumber" >
					<el-input v-model="ruleForm.equipmentnumber" placeholder="Equipment No." readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Device name" prop="devicename" >
					<el-input v-model="ruleForm.devicename" placeholder="Device name" clearable  :readonly="ro.devicename"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Device name" prop="devicename" >
					<el-input v-model="ruleForm.devicename" placeholder="Device name" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Equipment category" prop="equipmentclassification" >
					<el-input v-model="ruleForm.equipmentclassification" placeholder="Equipment category" clearable  :readonly="ro.equipmentclassification"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Equipment category" prop="equipmentclassification" >
					<el-input v-model="ruleForm.equipmentclassification" placeholder="Equipment category" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Borrow quantity" prop="quantity" >
					<el-input v-model.number="ruleForm.quantity" placeholder="Borrow quantity" clearable  :readonly="ro.quantity"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Borrow quantity" prop="quantity" >
					<el-input v-model="ruleForm.quantity" placeholder="Borrow quantity" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.cover" label="Cover" prop="cover" >
					<file-upload
						tip="Click to upload cover"
						action="file/upload"
						:limit="3"
						accept="image/*"
						:disabled="ro.cover"
						:multiple="true"
						:fileUrls="ruleForm.cover?ruleForm.cover:''"
						@change="coverUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.cover" label="Cover" prop="cover" >
					<img v-if="ruleForm.cover.substring(0,4)=='http'&&ruleForm.cover.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.cover" width="100" height="100" @click="imgPreView(ruleForm.tupian)">
					<img v-else-if="ruleForm.cover.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.cover.split(',')[0]" width="100" height="100" @click="imgPreView(ruleForm.tupian.split(',')[0])">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.cover.split(',')" :src="$base.url+item" width="100" height="100" @click="imgPreView($base.url+item)">
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Model" prop="model" >
					<el-input v-model="ruleForm.model" placeholder="Model" clearable  :readonly="ro.model"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Model" prop="model" >
					<el-input v-model="ruleForm.model" placeholder="Model" readonly></el-input>
				</el-form-item>
				<el-form-item class="date" v-if="type!='info'" label="Borrow time" prop="borrowtime" >
					<el-date-picker
						value-format="yyyy-MM-dd HH:mm:ss"
						v-model="ruleForm.borrowtime" 
						type="datetime"
						:readonly="ro.borrowtime"
						placeholder="Borrow time"
					></el-date-picker>
				</el-form-item>
				<el-form-item class="input" v-else-if="ruleForm.borrowtime" label="Borrow time" prop="borrowtime" >
					<el-input v-model="ruleForm.borrowtime" placeholder="Borrow time" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Student ID" prop="studentid" >
					<el-input v-model="ruleForm.studentid" placeholder="Student ID" clearable  :readonly="ro.studentid"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Student ID" prop="studentid" >
					<el-input v-model="ruleForm.studentid" placeholder="Student ID" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Student name" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="Student name" clearable  :readonly="ro.studentname"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Student name" prop="studentname" >
					<el-input v-model="ruleForm.studentname" placeholder="Student name" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Department" prop="department" >
					<el-input v-model="ruleForm.department" placeholder="Department" clearable  :readonly="ro.department"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Department" prop="department" >
					<el-input v-model="ruleForm.department" placeholder="Department" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="Mobile number" prop="mobilephonenumber" >
					<el-input v-model="ruleForm.mobilephonenumber" placeholder="Mobile number" clearable  :readonly="ro.mobilephonenumber"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="Mobile number" prop="mobilephonenumber" >
					<el-input v-model="ruleForm.mobilephonenumber" placeholder="Mobile number" readonly></el-input>
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="Return status" prop="returnstatus" >
					<el-select :disabled="ro.returnstatus" v-model="ruleForm.returnstatus" placeholder="Select Return status"  filterable>
						<el-option label="Returned" value="已归还"></el-option>
						<el-option label="Pending return" value="待归还"></el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="Return status" prop="returnstatus" >
					<span class="text">{{ returnStatusLabel(ruleForm.returnstatus) }}</span>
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
	import { 
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("Please enter an integer"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
				ro:{
					reservationnumber : false,
					equipmentnumber : false,
					devicename : false,
					equipmentclassification : false,
					quantity : false,
					cover : false,
					model : false,
					borrowtime : false,
					studentid : false,
					studentname : false,
					department : false,
					mobilephonenumber : false,
					returnstatus : false,
					purpose : false,
					sfsh : false,
					shhf : false,
				},
			
				ruleForm: {
					reservationnumber: this.getUUID(),
					equipmentnumber: '',
					devicename: '',
					equipmentclassification: '',
					quantity: '',
					cover: '',
					model: '',
					borrowtime: '',
					studentid: '',
					studentname: '',
					department: '',
					mobilephonenumber: '',
					returnstatus: '待归还',
					purpose: '',
					sfsh: '待审核',
					shhf: '',
				},
				rules: {
					reservationnumber: [
					],
					equipmentnumber: [
					],
					devicename: [
					],
					equipmentclassification: [
					],
					quantity: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					cover: [
					],
					model: [
					],
					borrowtime: [
					],
					studentid: [
					],
					studentname: [
					],
					department: [
					],
					mobilephonenumber: [
					],
					returnstatus: [
					],
					purpose: [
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
			this.ruleForm.borrowtime = this.getCurDateTime()
		},
		methods: {
			returnStatusLabel(val) {
				const map = { '已归还': 'Returned', '待归还': 'Pending return' };
				return map[val] || val || '';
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
						if(o=='reservationnumber'){
							this.ruleForm.reservationnumber = obj[o];
							this.ro.reservationnumber = true;
							continue;
						}
						if(o=='equipmentnumber'){
							this.ruleForm.equipmentnumber = obj[o];
							this.ro.equipmentnumber = true;
							continue;
						}
						if(o=='devicename'){
							this.ruleForm.devicename = obj[o];
							this.ro.devicename = true;
							continue;
						}
						if(o=='equipmentclassification'){
							this.ruleForm.equipmentclassification = obj[o];
							this.ro.equipmentclassification = true;
							continue;
						}
						if(o=='quantity'){
							this.ruleForm.quantity = obj[o];
							this.ro.quantity = true;
							continue;
						}
						if(o=='cover'){
							this.ruleForm.cover = obj[o];
							this.ro.cover = true;
							continue;
						}
						if(o=='model'){
							this.ruleForm.model = obj[o];
							this.ro.model = true;
							continue;
						}
						if(o=='borrowtime'){
							this.ruleForm.borrowtime = obj[o];
							this.ro.borrowtime = true;
							continue;
						}
						if(o=='studentid'){
							this.ruleForm.studentid = obj[o];
							this.ro.studentid = true;
							continue;
						}
						if(o=='studentname'){
							this.ruleForm.studentname = obj[o];
							this.ro.studentname = true;
							continue;
						}
						if(o=='department'){
							this.ruleForm.department = obj[o];
							this.ro.department = true;
							continue;
						}
						if(o=='mobilephonenumber'){
							this.ruleForm.mobilephonenumber = obj[o];
							this.ro.mobilephonenumber = true;
							continue;
						}
						if(o=='returnstatus'){
							this.ruleForm.returnstatus = obj[o];
							this.ro.returnstatus = true;
							continue;
						}
						if(o=='purpose'){
							this.ruleForm.purpose = obj[o];
							this.ro.purpose = true;
							continue;
						}
					}
					this.ruleForm.quantity = 0
					this.ro.quantity = false
					this.ruleForm.returnstatus = '待归还'; 				}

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
						if(((json.studentname!=''&&json.studentname) || json.studentname==0) && this.sessionTable!="users"){
							this.ruleForm.studentname = json.studentname
							this.ro.studentname = true;
						}
						if(((json.department!=''&&json.department) || json.department==0) && this.sessionTable!="users"){
							this.ruleForm.department = json.department
							this.ro.department = true;
						}
						if(((json.mobilephonenumber!=''&&json.mobilephonenumber) || json.mobilephonenumber==0) && this.sessionTable!="users"){
							this.ruleForm.mobilephonenumber = json.mobilephonenumber
							this.ro.mobilephonenumber = true;
						}
						if(this.sessionTable!="users") {
							this.ro.returnstatus = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
			
			},
			// Cascading select params

			async info(id) {
				await this.$http({
					url: `equipmentreservation/info/${id}`,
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
							if(this.ruleForm.cover!=null) {
								this.ruleForm.cover = this.ruleForm.cover.replace(new RegExp(this.$base.url,"g"),"");
							}
							var objcross = this.$storage.getObj('crossObj');
							var table = this.$storage.getObj('crossTable');
							if(objcross!=null) {
								if(!this.ruleForm.quantity&&this.ruleForm.quantity!=0){
									this.$message.error("Borrow quantity is required");
									return
								}
								if(objcross.quantity<this.ruleForm.quantity){
									this.$message.error("Insufficient borrow quantity");
									return
								}
							}
							if(!this.ruleForm.id) {
								delete this.ruleForm.userid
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
								// Cross-table calculation
								var objcross = this.$storage.getObj('crossObj');
								var table = this.$storage.get('crossTable');
							}
							let changeType = true
							let errMsg = ''
							await this.$http({
								url: `equipmentreservation/${!this.ruleForm.id ? "save" : "update"}`,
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
											this.parent.equipmentreservationCrossAddOrUpdateFlag = false;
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
				this.parent.equipmentreservationCrossAddOrUpdateFlag = false;
			},
			coverUploadChange(fileUrls) {
				this.ruleForm.cover = fileUrls;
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
