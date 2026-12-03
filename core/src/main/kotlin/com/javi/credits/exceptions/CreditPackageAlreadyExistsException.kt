package com.javi.credits.exceptions

import com.javi.credits.models.CreditPackageCode


class CreditPackageAlreadyExistsException(val code: CreditPackageCode) :
    Exception("Credit package with code $code already exists")