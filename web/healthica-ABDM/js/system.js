class system {
    static url = "";

    static async request(type, url, data = {}, headers = {}, isJSON = true) {
        const fullUrl = this.url + url;
        
        const options = {
            method: type,
            headers: headers
        };

        if (isJSON && type !== 'GET') {
                options.headers['Content-Type'] = 'application/json';
        } else {
            options.headers['Content-Type'] = 'application/x-www-form-urlencoded; charset=UTF-8';
        }

        if (type != 'GET')
            options.body = (isJSON && type !== 'GET') ? JSON.stringify(data) : new URLSearchParams(data);
        
        try {
            const response = await fetch(fullUrl, options);
            if (!response.ok) {
                throw response;
            }
            const result = isJSON ? await response.json() : await response.text();
            return isJSON ? escapeJsonHtml(result) : result;

        } catch (error) {
            let res;
            try {
                const errorText = await error.text();
                res = escapeJsonHtml(errorText);
            } catch (innerError) {
                res = { message: 'Request Failed' };
            }
            
            if (error.status == 401) {
            }

            return { status: false, message: res.message, error: error.status || 500 };
        }
    }
    
    static async refreshToken()
    {
        return this.request('GET', 'wrapr.do?dispatch=refreshToken');
    }
}