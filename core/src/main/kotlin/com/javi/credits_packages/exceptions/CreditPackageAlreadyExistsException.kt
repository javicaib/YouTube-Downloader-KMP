package com.javi.credits_packages.exceptions

import com.javi.credits_packages.models.CreditPackageCode


class CreditPackageAlreadyExistsException(val code: CreditPackageCode) :
    Exception("Credit package with code $code already exists")