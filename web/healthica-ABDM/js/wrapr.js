class wrapr {
    static url = "https://api.healthica.in/wrapr/"
    static auth = false;

    static encrypt = false;
    static encryption(encrypt) {
		return false;
        if (encrypt === undefined) {
            if ($.cookie('WraprEncrypt'))
                this.encrypt = $.cookie('WraprEncrypt', {path: '/'}) === 'true';
            return this.encrypt;
        } else {
            $.cookie('WraprEncrypt', encrypt);
            this.encrypt = encrypt;
            return encrypt;
        }
    }

    static async init()
    {
        const timestamp = Math.floor(Date.now() / 1000);

        if (localStorage.getItem('wraprData'))
            this.auth = JSON.parse(localStorage.getItem('wraprData'));

        if (this.auth === false || timestamp > this.auth?.expiry) {
            const result = await system.refreshToken();
            if (result.status !== true) return false;
            else {
                this.auth = result;
                localStorage.setItem('wraprData', JSON.stringify(result));
            }
        }
    }

    static async request(type, url, data = {}, headers = {}, isJSON = true, auth = true) {
        await this.init();
        const fullUrl = this.url + url;
        this.encryption();
        
        if (auth && this.auth.token !== null) {
            headers['Authorization'] = 'Bearer ' +  this.auth.token;
        }
    
        const options = {
            method: type,
            headers: {
                ...headers,
                'Encrypted': this.encrypt ? 'yes' : 'no',
            }
        };
        if (isJSON && type !== 'GET') {
            if (this.encrypt) {
                options.headers['Content-Type'] = 'encrypted/json';
            } else {
                options.headers['Content-Type'] = 'application/json';
            }
        } else {
            options.headers['Content-Type'] = 'application/x-www-form-urlencoded; charset=UTF-8';
        }

        options.body = (isJSON && type !== 'GET') ? JSON.stringify(data) : new URLSearchParams(data);
        
        if (this.encrypt) {
            options.body = await EAS.encrypt(options.body, this.auth.key1);
        }
        
        try {
            const response = await fetch(fullUrl, options);
            const isEncrypted = response.headers.get('Encrypted') === 'yes' || response.headers.get('Content-Type') === 'encrypted/json';
            if (!response.ok) {
                throw response;
            }

            if (isEncrypted) {
                const output = await response.text();
                const decrypted = await EAS.decrypt(output, this.auth.key2);
                const result = isJSON ? await JSON.parse(decrypted) : decrypted;
                return isJSON ? escapeJsonHtml(result) : result;
            } else {
                const result = isJSON ? await response.json() : await response.text();
                return isJSON ? escapeJsonHtml(result) : result;
            }

        } catch (error) {
            let res;
            try {
                const errorText = await error.text();
                res = escapeJsonHtml(errorText);
            } catch (innerError) {
                res = { message: 'Request Failed' };
            }
            

            return { status: false, message: res.message, error: error.status || 500 };
        }
    }

    static async mobileVerifyInit(loginId)
    {
        return wrapr.request('POST', 'v3/verify/mobile/init', {loginId});
    }

    static async aadhaarVerifyInit(loginId)
    {
        return wrapr.request('POST', 'v3/verify/aadhaar/init', {loginId});
    }

    static async abhaVerifyInit(loginId, mode)
    {
        return wrapr.request('POST', 'v3/verify/abhano/init', {loginId, mode});
    }

    static async aadhaarCreateInit(loginId)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/init', {loginId});
    }

    static async mobileVerifyOTP(txnId, otp)
    {
        return wrapr.request('POST', 'v3/verify/mobile/verify', {otp, txnId});
    }

    static async aadhaarVerifyOTP(txnId, otp)
    {
        return wrapr.request('POST', 'v3/verify/aadhaar/verify', {otp, txnId});
    }

    static async abhaVerifyOTP(txnId, otp)
    {
        return wrapr.request('POST', 'v3/verify/abhano/verify', {otp, txnId});
    }

    static async aadhaarCreateOTP(txnId, otp, mobile)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/verify', {otp, txnId, mobile});
    }

    static async verifySelectABHAno(txnId, ABHANumber)
    {
        return wrapr.request('POST', 'v3/verify/mobile/select', {ABHANumber, txnId});
    }

    static async profile(txnId)
    {
        return wrapr.request('POST', 'v3/abha/profile', {txnId});
    }

    static async ABHACard(txnId)
    {
        return wrapr.request('POST', 'v3/abha/card', {txnId});
    }

    static async sendLinkMobileOTP(txnId, mobile)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/linkMobile', {txnId, mobile});
    }

    static async verifyLinkMobileOTP(txnId, otp)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/verifyMobile', {txnId, otp});
    }

    static async createSuggestions(txnId)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/suggestion', {txnId});
    }
    
    static async createNewAddress(txnId, address)
    {
        return wrapr.request('POST', 'v3/create/aadhaar/new', {txnId, address});
    }

    static async searchPolicy(type, value)
    {
        return wrapr.request('POST', 'v3/policy/search', {type, value});
    }

    static async searchProfile(mobile, ABHANumber)
    {
        return wrapr.request('POST', 'v3/abha/searchProfile', {mobile, ABHANumber});
    }

    static async listConsent(page, search = "")
    {
        return await this.request('POST', 'v3/consent/list', {...page, search});
    }

    static async createConsent(abha, to, from, expiry_date, expiry_time, purpose, hitypes)
    {
        return await this.request('POST', 'v3/consent/create', {
            abha, to, from, purpose, expiry: expiry_date + ' ' + expiry_time, hitypes
        });
    }
    
    static async fetchConsentInfo(id) 
    {
        return await this.request('POST', 'v3/consent/info', {id});
    }

    static async pullRecords(id) 
    {
        return await this.request('POST', 'v3/consent/pull', {id, baseURL: `${this.url}v3/`});
    } 

    static async linkRecord(title, patient, records, hitype)
    {
        return await this.request('POST', 'v3/record/link', {title, patient, records, hitype});
    }

    static async deeplinkRecord(phone)
    {
        return await this.request('POST', 'v3/record/deeplink', {phone});
    }
}